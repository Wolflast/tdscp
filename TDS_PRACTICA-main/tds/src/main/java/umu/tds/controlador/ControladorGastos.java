package umu.tds.controlador;

import java.nio.file.*;
import java.time.*;
import java.util.*;
import java.util.stream.Collectors;
import umu.tds.importador.*;
import umu.tds.modelo.alerta.*;
import umu.tds.modelo.categoria.Categoria;
import umu.tds.modelo.cuenta.*;
import umu.tds.modelo.filtro.FiltroGastos;
import umu.tds.modelo.gasto.Gasto;
import umu.tds.modelo.notificacion.Notificacion;
import umu.tds.modelo.persona.Persona;
import umu.tds.repositorios.*;

//Puente entre las ventanas y los repositorios. Si un dato no es valido lanza IllegalArgumentException con un mensaje para mostrar al usuario.

public class ControladorGastos {

	private static final List<String> CATEGORIAS_PREDEFINIDAS = Arrays.asList("Alimentación", "Transporte",
			"Entretenimiento", "Otros");

	private static ControladorGastos instancia;

	private final IRepositorio<Gasto, Long> gastos;
	private final IRepositorio<Categoria, String> categorias;
	private final IRepositorio<Persona, String> personas;
	private final IRepositorio<Cuenta, Long> cuentas;
	private final IRepositorio<Alerta, Long> alertas;
	private final IRepositorio<Notificacion, Long> notificaciones;

	private FiltroGastos filtroActual; // null si no hay filtro
	private final List<Notificacion> pendientes = new ArrayList<>();
  

	public static synchronized ControladorGastos getInstancia() {
    
		if (instancia == null) {
      
			instancia = new ControladorGastos(RepositorioGasto.getInstancia(), RepositorioCategoria.getInstancia(),
					RepositorioPersona.getInstancia(), RepositorioCuenta.getInstancia(),
					RepositorioAlerta.getInstancia(), RepositorioNotificacion.getInstancia());
		}
    
		return instancia;
    
	}

  
	//Constructor publico para poder probarlo con otros repositorios
	public ControladorGastos(IRepositorio<Gasto, Long> gastos, IRepositorio<Categoria, String> categorias,
			IRepositorio<Persona, String> personas, IRepositorio<Cuenta, Long> cuentas,
			IRepositorio<Alerta, Long> alertas, IRepositorio<Notificacion, Long> notificaciones) {
		this.gastos = gastos;
		this.categorias = categorias;
		this.personas = personas;
		this.cuentas = cuentas;
		this.alertas = alertas;
		this.notificaciones = notificaciones;
		cargarRepositorios();
		for (String nombre : CATEGORIAS_PREDEFINIDAS) {
			if (categorias.get(nombre).isEmpty()) categorias.add(new Categoria(nombre));
      
		}
    
	}

	private void cargarRepositorios() {
		categorias.cargar();
		personas.cargar();
		cuentas.cargar();
		gastos.cargar();
		alertas.cargar();
		notificaciones.cargar();
	}

  
	// ---- Gastos ----

	public Gasto registrarGasto(float cantidad, Persona pagador, LocalDate fecha, Cuenta cuenta, Categoria categoria,
			String concepto) {
    
		validarGasto(cantidad, pagador, cuenta, categoria);
		Gasto gasto = new Gasto(0, cantidad, pagador, fecha, cuenta, categoria, limpiar(concepto));
		gastos.add(gasto);
		comprobarAlertas();
		return gasto;
    
	}

  
	public void editarGasto(Gasto gasto, float cantidad, Persona pagador, LocalDate fecha, Cuenta cuenta,
			Categoria categoria, String concepto) {
    
		exigirExistente(gasto);
		validarGasto(cantidad, pagador, cuenta, categoria);
		gasto.setCantidad(cantidad);
		gasto.setPersona(pagador);
		gasto.setFecha(fecha == null ? LocalDate.now() : fecha);
		gasto.setCuenta(cuenta);
		gasto.setCategoria(categoria);
		gasto.setConcepto(limpiar(concepto));
		gastos.update(gasto);
		comprobarAlertas();
    
	}

  
	public void eliminarGasto(Gasto gasto) {
    
		exigirExistente(gasto);
		gastos.remove(gasto.getId());
    
	}
  

	// Gastos de la tabla con el filtro si lo hay, ordenados
	public List<Gasto> obtenerGastos() {
    
		List<Gasto> lista = gastos.getAll();
		if (filtroActual != null) lista = filtroActual.filtrar(lista);
		return lista.stream()
				.sorted(Comparator.comparing(Gasto::getFecha).thenComparingLong(Gasto::getId).reversed())
				.collect(Collectors.toList());
    
	}

  
	// ---- Filtros y graficas ----
	public void aplicarFiltro(FiltroGastos filtro) {
		exigir(filtro != null, "No se ha indicado ningun filtro");
		filtroActual = filtro;
	}

  
	public void limpiarFiltro() {
		filtroActual = null;
	}

  
	public boolean hayFiltroActivo() {
		return filtroActual != null;
	}

  
	//Para el grafico circular
	public Map<Categoria, Double> totalPorCategoria() {
		return obtenerGastos().stream().collect(Collectors.groupingBy(Gasto::getCategoria, LinkedHashMap::new,
				Collectors.summingDouble(Gasto::getCantidad)));
	}

  
	// Para el grafico de barras
	public Map<YearMonth, Double> totalPorMes() {
		return obtenerGastos().stream().collect(Collectors.groupingBy(g -> YearMonth.from(g.getFecha()), TreeMap::new,
				Collectors.summingDouble(Gasto::getCantidad)));
	}

  
	// ---- Categorias ----
	public List<Categoria> obtenerCategorias() {
		return categorias.getAll();
	}

  
	public Categoria crearCategoria(String nombre) {
		exigir(nombre != null && !nombre.isBlank(), "El nombre de la categoria no puede estar vacio");
		String limpio = nombre.trim();
		exigir(categorias.getAll().stream().noneMatch(c -> c.getNombreCategoria().equalsIgnoreCase(limpio)),
				"Ya existe una categoria con ese nombre");
		Categoria categoria = new Categoria(limpio);
		categorias.add(categoria);
		return categoria;
	}

  
	// ---- Cuentas ----
	public Cuenta crearCuentaEquitativa(String nombre, List<String> nombresPersonas) {
		Cuenta cuenta = FactoriaCuentas.crearEquitativa(nombre, crearPersonas(nombresPersonas));
		guardarCuenta(cuenta);
		return cuenta;
	}

  
	public Cuenta crearCuentaPorcentajes(String nombre, Map<String, Float> porcentajesPorNombre) {
		exigir(porcentajesPorNombre != null && !porcentajesPorNombre.isEmpty(),
				"La cuenta debe tener al menos una persona");
		exigir(porcentajesPorNombre.values().stream().noneMatch(p -> p == null || p < 0),
				"Los porcentajes no pueden ser negativos");
		List<String> nombres = new ArrayList<>(porcentajesPorNombre.keySet());
		List<Persona> participantes = crearPersonas(nombres);
		Map<Persona, Float> porcentajes = new LinkedHashMap<>();
		for (int i = 0; i < participantes.size(); i++) {
			porcentajes.put(participantes.get(i), porcentajesPorNombre.get(nombres.get(i)));
		}
		Cuenta cuenta = FactoriaCuentas.crearPorcentual(nombre, porcentajes);
		guardarCuenta(cuenta);
		return cuenta;
	}
  
  
	public List<Cuenta> obtenerCuentas() {
		return cuentas.getAll();
	}
  
  
	public List<Persona> obtenerPersonasDeCuenta(Cuenta cuenta) {
		exigir(cuenta != null, "No se ha indicado la cuenta");
		return cuenta.getPersonasCuenta().stream().sorted(Comparator.comparing(Persona::getNombre))
				.collect(Collectors.toList());
	}
  
  
	//Saldo positivo = le deben dinero, negativo = debe el el dinero 
	public Map<Persona, Float> obtenerSaldos(Cuenta cuenta) {
		exigir(cuenta != null, "No se ha indicado la cuenta");
		List<Gasto> deLaCuenta = gastos.getAll().stream()
				.filter(g -> g.getCuenta() != null && g.getCuenta().getId() == cuenta.getId())
				.collect(Collectors.toList());
		Map<Persona, Float> saldos = new LinkedHashMap<>();
		for (Persona p : obtenerPersonasDeCuenta(cuenta)) {
			saldos.put(p, cuenta.getSaldoPersona(p, deLaCuenta));
		}
		return saldos;
    
	}

  
	// ---- Alertas y notificaciones ----

	// si categoria == null, la alerta es sobre todos los gastos
	public Alerta crearAlerta(TipoAlerta tipo, float limite, Categoria categoria) {
		exigir(tipo != null, "Hay que elegir el tipo de alerta");
		exigir(limite > 0, "El limite de la alerta debe ser mayor que 0");
		exigir(categoria == null || categorias.get(categoria.getNombreCategoria()).isPresent(),
				"La categoria seleccionada no existe");
		Alerta alerta = new Alerta(limite, crearEstrategia(tipo), Optional.ofNullable(categoria));
		alertas.add(alerta);
		comprobarAlertas();
		return alerta;
	}

  
	public void eliminarAlerta(Alerta alerta) {
		exigir(alerta != null && alertas.get(alerta.getId()).isPresent(), "La alerta no existe");
		alertas.remove(alerta.getId());
	}

  
	public List<Alerta> obtenerAlertas() {
		return alertas.getAll();
	}

  
	public boolean alertaSuperada(Alerta alerta) {
		exigir(alerta != null, "No se ha indicado la alerta");
		return alerta.superaLimite(gastos.getAll());
	}

  
	//Crea una notificacion por cada alerta superada que no se haya avisado ya en este periodo
	public List<Notificacion> comprobarAlertas() {
		List<Gasto> todos = gastos.getAll();
		List<Notificacion> existentes = notificaciones.getAll();
		List<Notificacion> nuevas = alertas.getAll().stream().filter(a -> a.superaLimite(todos))
				.filter(a -> !yaNotificada(a, existentes)).map(a -> new Notificacion(a.construirMensaje(), a))
				.collect(Collectors.toList());
		nuevas.forEach(notificaciones::add);
		pendientes.addAll(nuevas);
		return nuevas;
	}


	public List<Notificacion> obtenerNotificaciones() {
		return notificaciones.getAll().stream()
				.sorted(Comparator.comparing(Notificacion::getFecha).thenComparingLong(Notificacion::getId).reversed())
				.collect(Collectors.toList());
	}

	
	public List<Notificacion> recogerNotificacionesNuevas() {
		List<Notificacion> resultado = new ArrayList<>(pendientes);
		pendientes.clear();
		return resultado;
	}

  
	public void borrarHistorial() {
		notificaciones.getAll().forEach(n -> notificaciones.remove(n.getId()));
		pendientes.clear();
	}

  
	// ---- Importacion ----

	// Devuelve el numero de gastos importados pero si algo falla no se guarda nada
	public int importarGastos(Path ruta) {
		exigir(ruta != null && Files.isReadable(ruta), "No se puede leer el fichero indicado");
		IImportador importador = FactoriaImportador.crear(ruta);
		ResultadoImportacion resultado;
		try {
			resultado = importador.importar(ruta);
		} catch (RuntimeException e) {
			throw new IllegalArgumentException("El fichero tiene lineas invalidas: " + e.getMessage(), e);
		}
		exigir(resultado != null, "No se ha podido leer el fichero");

		Map<String, Cuenta> existentes = cuentas.getAll().stream()
				.collect(Collectors.toMap(Cuenta::getNombreCuenta, c -> c, (a, b) -> a));
		for (Gasto g : resultado.getGastos()) {
			exigir(g.getCantidad() > 0, "Hay un gasto con cantidad invalida: " + g.getConcepto());
			Cuenta existente = existentes.get(g.getCuenta().getNombreCuenta());
			exigir(existente == null || existente.getPersonasCuenta().contains(g.getPersona()),
					"La cuenta " + existente + " ya existe y no incluye a " + g.getPersona());
		}

		resultado.getCategorias().stream().filter(c -> categorias.get(c.getNombreCategoria()).isEmpty())
				.forEach(categorias::add);
		resultado.getPersonas().stream().filter(p -> personas.get(p.getDNI()).isEmpty()).forEach(personas::add);
		resultado.getCuentas().stream().filter(c -> !existentes.containsKey(c.getNombreCuenta()))
				.forEach(cuentas::add);
		for (Gasto g : resultado.getGastos()) {
			Cuenta existente = existentes.get(g.getCuenta().getNombreCuenta());
			if (existente != null) g.setCuenta(existente);
			gastos.add(g);
		}
		comprobarAlertas();
		return resultado.getGastos().size();
	}

  
	// ---- Auxiliares ----

	private List<Persona> crearPersonas(List<String> nombres) {
		exigir(nombres != null && !nombres.isEmpty(), "La cuenta debe tener al menos una persona");
		exigir(nombres.stream().noneMatch(n -> n == null || n.isBlank()), "Hay una persona sin nombre");
		List<Persona> lista = nombres.stream().map(n -> new Persona(n.trim())).collect(Collectors.toList());
		exigir(lista.stream().distinct().count() == lista.size(), "Hay personas repetidas en la cuenta");
		return lista;
	}

  
	// Las personas se guardan antes que la cuenta porque la cuenta depende de ellas
	private void guardarCuenta(Cuenta cuenta) {
		cuenta.getPersonasCuenta().stream().filter(p -> personas.get(p.getDNI()).isEmpty()).forEach(personas::add);
		cuentas.add(cuenta);
	}

  
	private void validarGasto(float cantidad, Persona pagador, Cuenta cuenta, Categoria categoria) {
		exigir(cantidad > 0, "La cantidad debe ser mayor que 0");
		exigir(categoria != null && categorias.get(categoria.getNombreCategoria()).isPresent(),
				"Hay que elegir una categoria existente");
		if (cuenta != null) {
			exigir(pagador != null, "Hay que indicar quien ha pagado el gasto de la cuenta");
			exigir(cuenta.getPersonasCuenta().contains(pagador), "La persona que paga no pertenece a la cuenta");
		}
	}

  
	private void exigirExistente(Gasto gasto) {
		exigir(gasto != null && gastos.get(gasto.getId()).isPresent(), "El gasto no existe");
	}

  
	private EstrategiaAlerta crearEstrategia(TipoAlerta tipo) {
		if (tipo == TipoAlerta.SEMANAL) return new EstrategiaAlertaSemanal();
		return new EstrategiaAlertaMensual();
	}

  
	private boolean yaNotificada(Alerta alerta, List<Notificacion> existentes) {
		LocalDate hoy = LocalDate.now();
		TipoAlerta tipo = alerta.getEstrategia().getTipo();
		return existentes.stream().filter(n -> n.getAlertaId() == alerta.getId()).anyMatch(n -> {
			if (tipo == TipoAlerta.SEMANAL) return !n.getFecha().isBefore(hoy.minusDays(7));
			return YearMonth.from(n.getFecha()).equals(YearMonth.from(hoy));
		});
	}

  
	private static String limpiar(String texto) {
		return texto == null ? "" : texto.trim();
	}

  
	private static void exigir(boolean condicion, String mensaje) {
		if (!condicion) throw new IllegalArgumentException(mensaje);
	}
}



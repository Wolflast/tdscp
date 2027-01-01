package umu.tds.persistencia;

import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import umu.tds.modelo.alerta.Alerta;
import umu.tds.modelo.alerta.EstrategiaAlertaMensual;
import umu.tds.modelo.categoria.Categoria;
import umu.tds.modelo.cuenta.Cuenta;
import umu.tds.modelo.cuenta.FactoriaCuentas;
import umu.tds.modelo.gasto.Gasto;
import umu.tds.modelo.notificacion.Notificacion;
import umu.tds.modelo.persona.Persona;
import umu.tds.repositorios.RepositorioAlerta;
import umu.tds.repositorios.RepositorioCategoria;
import umu.tds.repositorios.RepositorioCuenta;
import umu.tds.repositorios.RepositorioGasto;
import umu.tds.repositorios.RepositorioNotificacion;
import umu.tds.repositorios.RepositorioPersona;

public class PruebaPersistencia {
	public static void main(String[] args) throws Exception {
		Path directorioTrabajo = Path.of("").toAbsolutePath().normalize();
		Path directorioProyecto = localizarDirectorioProyecto().toAbsolutePath().normalize();
		if (!directorioTrabajo.equals(directorioProyecto)) {
			throw new IllegalStateException("Ejecuta la prueba con el directorio de trabajo en " + directorioProyecto);
		}

		try {
			probarRepositorios(BaseDatos.getInstancia().getConexion());
			System.out.println("Prueba de persistencia superada.");
		} finally {
			BaseDatos.getInstancia().close();
		}
	}

	private static Path localizarDirectorioProyecto() {
		Path directorio = Path.of("").toAbsolutePath();
		while (directorio != null) {
			if (Files.isRegularFile(directorio.resolve("pom.xml"))) return directorio;
			Path subproyecto = directorio.resolve("tds");
			if (Files.isRegularFile(subproyecto.resolve("pom.xml"))) return subproyecto;
			directorio = directorio.getParent();
		}
		throw new IllegalStateException("No se encontró el directorio del proyecto tds");
	}

	private static void probarRepositorios(Connection conexion) throws SQLException {
		String sufijo = UUID.randomUUID().toString();
		Categoria categoria = new Categoria("Prueba-" + sufijo);
		Persona persona = new Persona("Persona-" + sufijo, "DNI-" + sufijo);

		RepositorioCategoria categorias = RepositorioCategoria.getInstancia();
		RepositorioPersona personas = RepositorioPersona.getInstancia();
		RepositorioCuenta cuentas = RepositorioCuenta.getInstancia();
		RepositorioGasto gastos = RepositorioGasto.getInstancia();
		RepositorioAlerta alertas = RepositorioAlerta.getInstancia();
		RepositorioNotificacion notificaciones = RepositorioNotificacion.getInstancia();

		categorias.add(categoria);
		personas.add(persona);
		comprobar(categorias.get(categoria.getNombreCategoria()).isPresent(), "lectura de categoría");
		comprobar(personas.get(persona.getNombre()).isPresent(), "lectura de persona");
		comprobarFilas(conexion, "SELECT COUNT(*) FROM Categorias WHERE nombre = ?", 1,
				categoria.getNombreCategoria());
		comprobarFilas(conexion, "SELECT COUNT(*) FROM Personas WHERE nombre = ?", 1, persona.getNombre());

		Cuenta cuenta = FactoriaCuentas.crearEquitativa("Cuenta-" + sufijo, List.of(persona));
		cuentas.add(cuenta);
		comprobar(cuenta.getId() > 0, "clave generada de cuenta");
		comprobarFilas(conexion, "SELECT COUNT(*) FROM Cuentas WHERE id = ? AND nombre = ?", 1,
				cuenta.getId(), cuenta.getNombreCuenta());
		comprobarFilas(conexion,
				"SELECT COUNT(*) FROM CuentaPersonas WHERE cuentaId = ? AND personaId = ? AND porcentaje = ?",
				1, cuenta.getId(), persona.getNombre(), 100.0);
		cuentas.cargar();
		comprobar(cuentas.get(cuenta.getId()).orElseThrow().getPorcentajesDeParticipantes().containsKey(persona),
				"recarga de participantes de cuenta");

		LocalDate fecha = LocalDate.now();
		Gasto gasto = new Gasto(23.5f, persona, fecha, cuenta, categoria, "Gasto-" + sufijo);
		gastos.add(gasto);
		comprobarFilas(conexion,
				"SELECT COUNT(*) FROM Gastos WHERE id = ? AND cantidad = ? AND fecha = ? AND categoriaId = ? "
						+ "AND cuentaId = ? AND personaId = ? AND concepto = ?",
				1, gasto.getId(), 23.5, fecha.toString(), categoria.getNombreCategoria(), cuenta.getId(),
				persona.getNombre(), gasto.getConcepto());
		gastos.cargar();
		comprobar(gastos.get(gasto.getId()).isPresent(), "recarga de gasto");

		Alerta alerta = new Alerta(50.0f, new EstrategiaAlertaMensual(), Optional.of(categoria));
		alertas.add(alerta);
		comprobarFilas(conexion,
				"SELECT COUNT(*) FROM Alertas WHERE id = ? AND limite = ? AND estrategia = ? AND categoriaId = ?",
				1, alerta.getId(), 50.0, "MENSUAL", categoria.getNombreCategoria());
		alertas.cargar();
		comprobar(alertas.get(alerta.getId()).orElseThrow().getEstrategia() instanceof EstrategiaAlertaMensual,
				"recarga de estrategia mensual");

		Notificacion notificacion = new Notificacion("Aviso-" + sufijo, alerta);
		notificaciones.add(notificacion);
		comprobarFilas(conexion,
				"SELECT COUNT(*) FROM Notificaciones WHERE id = ? AND mensaje = ? AND alertaId = ?",
				1, notificacion.getId(), notificacion.getMensaje(), alerta.getId());
		notificaciones.cargar();
		comprobar(notificaciones.get(notificacion.getId()).isPresent(), "recarga de notificación");

		notificaciones.remove(notificacion.getId());
		gastos.remove(gasto.getId());
		alertas.remove(alerta.getId());
		cuentas.remove(cuenta.getId());
		personas.remove(persona.getNombre());
		categorias.remove(categoria.getNombreCategoria());
		comprobarFilas(conexion, "SELECT COUNT(*) FROM Notificaciones WHERE id = ?", 0, notificacion.getId());
		comprobarFilas(conexion, "SELECT COUNT(*) FROM Gastos WHERE id = ?", 0, gasto.getId());
		comprobarFilas(conexion, "SELECT COUNT(*) FROM Alertas WHERE id = ?", 0, alerta.getId());
		comprobarFilas(conexion, "SELECT COUNT(*) FROM Cuentas WHERE id = ?", 0, cuenta.getId());
		comprobarFilas(conexion, "SELECT COUNT(*) FROM Personas WHERE nombre = ?", 0, persona.getNombre());
		comprobarFilas(conexion, "SELECT COUNT(*) FROM Categorias WHERE nombre = ?", 0,
				categoria.getNombreCategoria());
	}

	private static void comprobarFilas(Connection conexion, String sql, int esperado, Object... parametros)
			throws SQLException {
		try (PreparedStatement pstmt = conexion.prepareStatement(sql)) {
			for (int i = 0; i < parametros.length; i++) pstmt.setObject(i + 1, parametros[i]);
			try (ResultSet rs = pstmt.executeQuery()) {
				if (!rs.next() || rs.getInt(1) != esperado) {
					throw new AssertionError("Resultado inesperado para la consulta: " + sql);
				}
			}
		}
	}

	private static void comprobar(boolean condicion, String prueba) {
		if (!condicion) throw new AssertionError("Falló la prueba: " + prueba);
	}
}
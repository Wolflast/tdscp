package umu.tds.repositorios;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import umu.tds.modelo.cuenta.Cuenta;
import umu.tds.modelo.cuenta.FactoriaCuentas;
import umu.tds.modelo.cuenta.TipoCuenta;
import umu.tds.modelo.persona.Persona;
import umu.tds.persistencia.BaseDatos;
import umu.tds.persistencia.PersistenciaException;

public class RepositorioCuenta implements IRepositorio<Cuenta, Long> {
	
	 private static RepositorioCuenta instancia;
	 private Map<Long, Cuenta> cuentasAlmacenadas = new LinkedHashMap<>();;
	 
	 public static RepositorioCuenta getInstancia() {
	        if (instancia == null) instancia = new RepositorioCuenta();
	        return instancia;
	 }
	 
	 private RepositorioCuenta() {}

	@Override
	public void add(Cuenta cuenta) {
		Connection conexion=BaseDatos.getInstancia().getConexion();
		String sqlCuenta=" INSERT INTO Cuentas (nombre,tipo) VALUES (?,?) ";
		String sqlPersona = "INSERT INTO CuentaPersonas (cuentaId, personaId, porcentaje) VALUES (?, ?, ?)";
		
		try {
			conexion.setAutoCommit(false);
		
			// Guardamos la id de la cuenta
			try (PreparedStatement pstmt = conexion.prepareStatement(sqlCuenta, Statement.RETURN_GENERATED_KEYS)){
				pstmt.setString(1, cuenta.getNombreCuenta());
				pstmt.setString(2, cuenta.getTipo().name());
				pstmt.executeUpdate();
				try (ResultSet rs = pstmt.getGeneratedKeys()) {
				    if (rs.next()) {
				        cuenta.setId(rs.getLong(1));
				    }
				}
				
				this.cuentasAlmacenadas.put(cuenta.getId(), cuenta);
			}
			
			// Guardamos los porcentajes
			try (PreparedStatement pstmt = conexion.prepareStatement(sqlPersona)) {
	            for (var entry : cuenta.getPorcentajesDeParticipantes().entrySet()) {
	                pstmt.setLong(1, cuenta.getId());
	                pstmt.setString(2, entry.getKey().getNombre());
	                pstmt.setFloat(3, entry.getValue());
	                pstmt.addBatch();
	            }
	            pstmt.executeBatch();
	            
	        }
			conexion.commit();
			
			this.cuentasAlmacenadas.put(cuenta.getId(), cuenta);
			
			
		} catch (SQLException e) {
	        try {
	            conexion.rollback(); // Falla la transacción se cancela todo
	        } catch (SQLException ex) {
	            ex.printStackTrace();
	        }
	        e.printStackTrace();
	        throw new RuntimeException(e);
	    } finally {
	        try {
	            conexion.setAutoCommit(true); // Termina exitosamente la transaccion
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	    }
	}

	@Override
	public void update(Cuenta entidad) {
		// En principio una cuenta no se puede editar
		
	}

	@Override
	public void remove(Long id) {

		String sqlPersonas = "DELETE FROM CuentaPersonas WHERE cuentaId = ?";
		String sqlCuenta = "DELETE FROM Cuentas WHERE id = ?";
		
		Connection conexion = BaseDatos.getInstancia().getConexion();
		try {
			conexion.setAutoCommit(false);

			try (PreparedStatement pstmt = conexion.prepareStatement(sqlPersonas)) {
				pstmt.setLong(1, id);
				pstmt.executeUpdate();
			}

			try (PreparedStatement pstmt = conexion.prepareStatement(sqlCuenta)) {
				pstmt.setLong(1, id);
				pstmt.executeUpdate();
			}

			conexion.commit();
			this.cuentasAlmacenadas.remove(id);

		} catch (SQLException e) {
			try {
				conexion.rollback();
			} catch (SQLException ex) {
				ex.printStackTrace();
			}
			throw new PersistenciaException("Error al eliminar la cuenta con id: " + id, e);
		} finally {
			try {
				conexion.setAutoCommit(true);
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
		
	}

	@Override
	public Optional<Cuenta> get(Long id) {
		
		return Optional.ofNullable(this.cuentasAlmacenadas.get(id));
	}

	@Override
	public List<Cuenta> getAll() {
		
		return new ArrayList<>(this.cuentasAlmacenadas.values());
	}

	@Override
	public void cargar() {
		
		String sqlPersonas = "SELECT cuentaId, personaId, porcentaje FROM CuentaPersonas";
		String sqlCuentas = "SELECT id, nombre, tipo FROM Cuentas";
		
		RepositorioPersona repoPersona = RepositorioPersona.getInstancia();
		Map<Long, Map<Persona,Float>> participantesPorCuenta = new HashMap<>();
		Map<Long, Cuenta> cargadas = new LinkedHashMap<>();
		
		Connection conexion = BaseDatos.getInstancia().getConexion();
		
		try(PreparedStatement pstmt = conexion.prepareStatement(sqlPersonas);
				ResultSet rs = pstmt.executeQuery()) {
			
			while (rs.next()) {
				long cuentaId = rs.getLong("cuentaId");
				String personaId = rs.getString("personaId");
				float porcentaje = rs.getFloat("porcentaje");
				
				Persona persona = repoPersona.get(personaId).orElseThrow(() -> new PersistenciaException("No se encontró la persona al cargar las cuentas"));
				participantesPorCuenta.computeIfAbsent(cuentaId, k -> new LinkedHashMap<>())
				.put(persona, porcentaje);
				
			}
			
			
			
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		try(PreparedStatement pstmt = conexion.prepareStatement(sqlCuentas);
				ResultSet rs = pstmt.executeQuery()) {
			
			while (rs.next()) {
				
				long id = rs.getLong("id");
				String nombreCuenta = rs.getString("nombre");
				String tipoString = rs.getString("tipo");
				
				Map<Persona, Float> personas = participantesPorCuenta.get(id);
				Cuenta cuenta = this.crearCuenta(id, nombreCuenta, tipoString, personas);
				cuenta.setId(id);
				cargadas.put(id, cuenta);
				
			}
			
			this.cuentasAlmacenadas.putAll(cargadas);
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
	private Cuenta crearCuenta(long id, String nombre, String tipoString, Map<Persona,Float> personas) {
		
		TipoCuenta tipo;
		
		tipo = TipoCuenta.valueOf(tipoString);
		
		switch (tipo) {
		
		case EQUITATIVA: return FactoriaCuentas.crearEquitativa(nombre, new ArrayList<>(personas.keySet()));
		case PORCENTAJES: return FactoriaCuentas.crearPorcentual(nombre, personas);
		}
		return null;
		
	}



}

package umu.tds.repositorios;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;
import java.util.Optional;

import umu.tds.modelo.cuenta.Cuenta;
import umu.tds.persistencia.BaseDatos;

public class RepositorioCuenta implements IRepositorio<Cuenta, Long> {
	 private static RepositorioCuenta instancia;
	 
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
			}
			
			// Guardamos los porcentajes
			try (PreparedStatement pstmt = conexion.prepareStatement(sqlPersona)) {
	            for (var entry : cuenta.getPorcentajesDeParticipantes().entrySet()) {
	                pstmt.setLong(1, cuenta.getId());
	                pstmt.setString(2, entry.getKey().getDNI());
	                pstmt.setFloat(3, entry.getValue());
	                pstmt.addBatch();
	            }
	            pstmt.executeBatch();
	            
	        }
			conexion.commit();
			
			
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
		// TODO Auto-generated method stub
		
	}

	@Override
	public void remove(Long id) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public Optional<Cuenta> get(Long id) {
		// TODO Auto-generated method stub
		return Optional.empty();
	}

	@Override
	public List<Cuenta> getAll() {
		// TODO Auto-generated method stub
		return null;
	}



}

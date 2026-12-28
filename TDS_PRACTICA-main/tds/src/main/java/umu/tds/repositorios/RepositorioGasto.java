package umu.tds.repositorios;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;
import java.util.Optional;

import umu.tds.modelo.gasto.Gasto;
import umu.tds.persistencia.BaseDatos;

public class RepositorioGasto implements IRepositorio<Gasto, Long> {
	 private static RepositorioGasto instancia;
	 
	 public static RepositorioGasto getInstancia() {
	        if (instancia == null) instancia = new RepositorioGasto();
	        return instancia;
	 }
	 
	 private RepositorioGasto() {}

	@Override
	public void add(Gasto gasto) {
		String sql=" INSERT INTO Gastos (gasto,fecha,categoriaId,cuentaId,personaId) VALUES (?,?,?,?,?) ";
		Connection conexion=BaseDatos.getInstancia().getConexion();
		try (PreparedStatement pstmt = conexion.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)){
			
			
			// Sacar el id de la cuenta
			String fecha=gasto.getFecha().toString();
			String nombreCategoria=gasto.getCategoria().getNombreCategoria();
			long cuentaId=gasto.getCuenta().getId();
			String personaId=gasto.getPersona().getDNI();
			
			pstmt.setFloat(1, gasto.getCantidad());
			pstmt.setString(2,fecha);
			pstmt.setString(3, nombreCategoria);
			pstmt.setLong(4, cuentaId);
			pstmt.setString(5, personaId);
			
			pstmt.executeUpdate();
			
			try (ResultSet rs = pstmt.getGeneratedKeys()) {
			    if (rs.next()) {
			        gasto.setId(rs.getLong(1));
			    }
			}
			
			
			
			
			
			
		} catch  (SQLException e) {
			e.printStackTrace();
			throw new RuntimeException(e);
		}
		
	}

	@Override
	public void update(Gasto entidad) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void remove(Long id) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public Optional<Gasto> get(Long id) {
		// TODO Auto-generated method stub
		return Optional.empty();
	}

	@Override
	public List<Gasto> getAll() {
		// TODO Auto-generated method stub
		return null;
	}



}

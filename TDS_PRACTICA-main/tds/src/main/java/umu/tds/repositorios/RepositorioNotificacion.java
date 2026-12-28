package umu.tds.repositorios;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;
import java.util.Optional;

import umu.tds.modelo.notificacion.Notificacion;
import umu.tds.persistencia.BaseDatos;

public class RepositorioNotificacion implements IRepositorio<Notificacion, Long> {
	 private static RepositorioNotificacion instancia;
	 
	 public static RepositorioNotificacion getInstancia() {
	        if (instancia == null) instancia = new RepositorioNotificacion();
	        return instancia;
	 }
	 
	 private RepositorioNotificacion() {}
	 
	@Override
	public void add(Notificacion notificacion) {
		String sql=" INSERT INTO Notificaciones (mensaje,fecha,alertaId) VALUES (?,?,?)";
		Connection conexion=BaseDatos.getInstancia().getConexion();
		try(PreparedStatement pstmt = conexion.prepareStatement(sql,Statement.RETURN_GENERATED_KEYS)){
			String fecha=notificacion.getFecha().toString();
			pstmt.setString(1, notificacion.getMensaje());
			pstmt.setString(2, fecha);
			pstmt.setLong(3,notificacion.getAlertaId());
			pstmt.executeUpdate();
			
			try (ResultSet rs = pstmt.getGeneratedKeys()) {
			    if (rs.next()) {
			        notificacion.setId(rs.getLong(1));
			    }
			}
			
		}catch (SQLException e) {
			e.printStackTrace();
			throw new RuntimeException(e);
		}
		
	}

	@Override
	public void update(Notificacion entidad) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void remove(Long id) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public Optional<Notificacion> get(Long id) {
		// TODO Auto-generated method stub
		return Optional.empty();
	}

	@Override
	public List<Notificacion> getAll() {
		// TODO Auto-generated method stub
		return null;
	}



}

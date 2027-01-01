package umu.tds.repositorios;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import umu.tds.modelo.alerta.Alerta;
import umu.tds.modelo.notificacion.Notificacion;
import umu.tds.persistencia.BaseDatos;
import umu.tds.persistencia.PersistenciaException;

public class RepositorioNotificacion implements IRepositorio<Notificacion, Long> {
	
	 private static RepositorioNotificacion instancia;
	 private Map<Long,Notificacion> notificacionesAlmacenadas  = new LinkedHashMap<>();
	 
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
			
			this.notificacionesAlmacenadas.putIfAbsent(notificacion.getId(), notificacion);
			
		}catch (SQLException e) {
			e.printStackTrace();
			throw new RuntimeException(e);
		}
		
	}

	@Override
	public void update(Notificacion entidad) {
		// En principio las notificaciones no se pueden editar
		
	}

	@Override
	public void remove(Long id) {
		
		String sql = "DELETE FROM Notificaciones WHERE id = ?";
		Connection conexion=BaseDatos.getInstancia().getConexion();
		try (PreparedStatement pstmt = conexion.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)){

			pstmt.setLong(1, id);
			pstmt.executeUpdate();
			this.notificacionesAlmacenadas.remove(id);

		} catch (SQLException e) { throw new PersistenciaException("Error al eliminar la persona con id: " + id);}

		
	}

	@Override
	public Optional<Notificacion> get(Long id) {

		return Optional.ofNullable(this.notificacionesAlmacenadas.get(id));
	}

	@Override
	public List<Notificacion> getAll() {

		return new ArrayList<>(this.notificacionesAlmacenadas.values());
	}

	@Override
	public void cargar() {
		
		String sql = "Select id, mensaje, fecha, alertaId FROM Notificaciones";
		
		RepositorioAlerta repoAlertas = RepositorioAlerta.getInstancia();
		Map<Long, Notificacion> cargados = new LinkedHashMap<>();
		
Connection conexion = BaseDatos.getInstancia().getConexion();
		
		try(PreparedStatement pstmt = conexion.prepareStatement(sql);
				ResultSet rs = pstmt.executeQuery()) {
			
			while (rs.next()) {
				
				long id = rs.getLong("id");
				String mensaje = rs.getString("mensaje");
				LocalDate fecha = LocalDate.parse(rs.getString("fecha"));
				long alertaId = rs.getLong("alertaId");
				
				Alerta alerta = repoAlertas.get(alertaId).orElseThrow(() -> new PersistenciaException("No se ha encontrado una alerta con el id: " + alertaId));
				Notificacion n = new Notificacion(mensaje, alerta, fecha);
				n.setId(id);
				
				cargados.put(id, n);
				
				
			}
			
			this.notificacionesAlmacenadas.putAll(cargados);
			
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}



}

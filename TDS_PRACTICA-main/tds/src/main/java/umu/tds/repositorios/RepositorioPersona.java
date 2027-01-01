package umu.tds.repositorios;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import umu.tds.modelo.persona.Persona;
import umu.tds.persistencia.BaseDatos;
import umu.tds.persistencia.PersistenciaException;

public class RepositorioPersona implements IRepositorio<Persona, String> {
	
	 private static RepositorioPersona instancia;
	 private Map<String, Persona> personasAlmacenadas = new LinkedHashMap<>();
	 
	 public static RepositorioPersona getInstancia() {
	        if (instancia == null) instancia = new RepositorioPersona();
	        return instancia;
	 }
	 
	 private RepositorioPersona() {}
	
	@Override
	public void add(Persona persona) {
		Connection conexion=BaseDatos.getInstancia().getConexion();
		String sql=" INSERT INTO Personas (nombre) VALUES (?)";
		try (PreparedStatement pstmt = conexion.prepareStatement(sql)){
			pstmt.setString(1, persona.getNombre());
			pstmt.executeUpdate();
			this.personasAlmacenadas.putIfAbsent(persona.getNombre(), persona);
			}
		 catch (SQLException e) {
			e.printStackTrace();
			throw new RuntimeException(e);
		}
		
	}

	@Override
	public void update(Persona entidad) {
		// En principio las personas no se pueden editar
		
	}

	@Override
	public void remove(String id) {
		
		String sql = "DELETE FROM Personas WHERE nombre = ?";
		Connection conexion=BaseDatos.getInstancia().getConexion();
		try (PreparedStatement pstmt = conexion.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)){

			pstmt.setString(1, id);
			pstmt.executeUpdate();
			this.personasAlmacenadas.remove(id);

		} catch (SQLException e) { throw new PersistenciaException("Error al eliminar la persona con id: " + id);}

		
	}

	@Override
	public Optional<Persona> get(String id) {
		// TODO Auto-generated method stub
		return Optional.ofNullable(this.personasAlmacenadas.get(id));
	}

	@Override
	public List<Persona> getAll() {
		// TODO Auto-generated method stub
		return new ArrayList<>(this.personasAlmacenadas.values());
	}

	@Override
	public void cargar() {
		String sql = "SELECT nombre FROM Personas";
		
		Map<String, Persona> cargadas = new HashMap<>();
		Connection conexion=BaseDatos.getInstancia().getConexion();
		
		try (PreparedStatement pstmt = conexion.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
				ResultSet rs = pstmt.executeQuery()) {
			
			
			while (rs.next()) {
				
				String nombre = rs.getString("nombre");
				cargadas.put(nombre, new Persona(nombre));
			}
			
			this.personasAlmacenadas.putAll(cargadas);
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
	}

}

package umu.tds.repositorios;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

import umu.tds.modelo.persona.Persona;
import umu.tds.persistencia.BaseDatos;

public class RepositorioPersona implements IRepositorio<Persona, String> {
	 private static RepositorioPersona instancia;
	 
	 public static RepositorioPersona getInstancia() {
	        if (instancia == null) instancia = new RepositorioPersona();
	        return instancia;
	 }
	 
	 private RepositorioPersona() {}
	
	@Override
	public void add(Persona persona) {
		Connection conexion=BaseDatos.getInstancia().getConexion();
		String sql=" INSERT INTO Personas (nombre,id) VALUES (?,?)";
		try (PreparedStatement pstmt = conexion.prepareStatement(sql)){
			pstmt.setString(1, persona.getNombre());
			pstmt.setString(2, persona.getDNI());
			pstmt.executeUpdate();
			}
		 catch (SQLException e) {
			e.printStackTrace();
			throw new RuntimeException(e);
		}
		
	}

	@Override
	public void update(Persona entidad) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void remove(String id) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public Optional<Persona> get(String id) {
		// TODO Auto-generated method stub
		return Optional.empty();
	}

	@Override
	public List<Persona> getAll() {
		// TODO Auto-generated method stub
		return null;
	}

}

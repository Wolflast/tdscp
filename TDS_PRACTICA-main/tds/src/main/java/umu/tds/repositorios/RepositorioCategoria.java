package umu.tds.repositorios;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

import umu.tds.modelo.categoria.Categoria;
import umu.tds.persistencia.BaseDatos;

public class RepositorioCategoria implements IRepositorio<Categoria, String>  {
	 private static RepositorioCategoria instancia;
	 
	 public static RepositorioCategoria getInstancia() {
	        if (instancia == null) instancia = new RepositorioCategoria();
	        return instancia;
	 }
	 
	 private RepositorioCategoria() {}

	@Override
	public void add(Categoria categoria) {
		String sql=" INSERT INTO Categorias (nombre) VALUES (?)";
		Connection conexion=BaseDatos.getInstancia().getConexion();
		try (PreparedStatement pstmt = conexion.prepareStatement(sql)){
			pstmt.setString(1,categoria.getNombreCategoria());
			pstmt.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
			throw new RuntimeException(e);
		}
		
	}

	@Override
	public void update(Categoria entidad) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void remove(String id) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public Optional<Categoria> get(String id) {
		// TODO Auto-generated method stub
		return Optional.empty();
	}

	@Override
	public List<Categoria> getAll() {
		// TODO Auto-generated method stub
		return null;
	}


}

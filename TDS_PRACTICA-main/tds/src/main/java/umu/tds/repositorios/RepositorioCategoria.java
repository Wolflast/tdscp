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

import umu.tds.modelo.alerta.Alerta;
import umu.tds.modelo.alerta.EstrategiaAlerta;
import umu.tds.modelo.categoria.Categoria;
import umu.tds.persistencia.BaseDatos;
import umu.tds.persistencia.PersistenciaException;

public class RepositorioCategoria implements IRepositorio<Categoria, String>  {
	
	 private static RepositorioCategoria instancia;
	 private Map<String, Categoria> categoriasAlmacenadas = new LinkedHashMap<>();
	 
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
			this.categoriasAlmacenadas.putIfAbsent(categoria.getNombreCategoria(), categoria);
		} catch (SQLException e) {
			e.printStackTrace();
			throw new RuntimeException(e);
		}
		
	}

	@Override
	public void update(Categoria entidad) {
		
		//En principio las categorias no se pueden modificar
		
	}

	@Override
	public void remove(String id) {
		
		String sql = "DELETE FROM Categorias WHERE nombre = ?";
		Connection conexion=BaseDatos.getInstancia().getConexion();
		try (PreparedStatement pstmt = conexion.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)){

			pstmt.setString(1, id);
			pstmt.executeUpdate();
			this.categoriasAlmacenadas.remove(id);

		} catch (SQLException e) { throw new PersistenciaException("Error al eliminar la categoria con id: " + id);}

		
	}

	@Override
	public Optional<Categoria> get(String id) {
		// TODO Auto-generated method stub
		return Optional.ofNullable(this.categoriasAlmacenadas.get(id));
	}

	@Override
	public List<Categoria> getAll() {
		// TODO Auto-generated method stub
		return new ArrayList<Categoria>(this.categoriasAlmacenadas.values());
	}

	@Override
	public void cargar() {
		
		String sql = "SELECT nombre FROM Categorias";
		Map<String, Categoria> cargados = new LinkedHashMap<>();

		Connection conexion = BaseDatos.getInstancia().getConexion();
		try (PreparedStatement pstmt = conexion.prepareStatement(sql);
				ResultSet rs = pstmt.executeQuery()) {

			while (rs.next()) {

				String categoriaId = rs.getString("nombre");

				Categoria c = new Categoria(categoriaId);
				cargados.put(categoriaId, c);
			}
			
			this.categoriasAlmacenadas.putAll(cargados);

		} catch (SQLException e) {
			
			throw new PersistenciaException("Error al cargar las alarmas");
		}
		
	}


}

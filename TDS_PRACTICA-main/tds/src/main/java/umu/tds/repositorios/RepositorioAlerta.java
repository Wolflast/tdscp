package umu.tds.repositorios;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;
import java.util.Optional;

import umu.tds.modelo.alerta.Alerta;
import umu.tds.modelo.categoria.Categoria;
import umu.tds.persistencia.BaseDatos;

public class RepositorioAlerta implements IRepositorio<Alerta, Long> {
	 private static RepositorioAlerta instancia;
	 
	 public static RepositorioAlerta getInstancia() {
	        if (instancia == null) instancia = new RepositorioAlerta();
	        return instancia;
	 }
	 
	 private RepositorioAlerta() {}

	@Override
	public void add(Alerta alerta) {
		String sql=" INSERT INTO Alertas (limite,estrategia,categoriaId) VALUES (?,?,?)";
		Connection conexion=BaseDatos.getInstancia().getConexion();
		try(PreparedStatement pstmt = conexion.prepareStatement(sql,Statement.RETURN_GENERATED_KEYS)){
			String estrategia=alerta.getEstrategia().getTipo().name();
			String nombreCategoria = alerta.getCategoria()
				    .map(Categoria::getNombreCategoria)
				    .orElse(null);
			pstmt.setFloat(1, alerta.getLimite());
			pstmt.setString(2, estrategia);
			pstmt.setString(3, nombreCategoria);
			
			pstmt.executeUpdate();
			ResultSet rs=pstmt.getGeneratedKeys();
			if(rs.next()) {
				long codigo=rs.getLong(1);
				alerta.setId(codigo);
			}
		} catch (SQLException e) {
			e.printStackTrace();
			throw new  RuntimeException(e);
		}
				
		
	}

	@Override
	public void update(Alerta entidad) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void remove(Long id) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public Optional<Alerta> get(Long id) {
		// TODO Auto-generated method stub
		return Optional.empty();
	}

	@Override
	public List<Alerta> getAll() {
		// TODO Auto-generated method stub
		return null;
	}



}

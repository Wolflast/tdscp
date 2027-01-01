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

import umu.tds.modelo.gasto.Gasto;
import umu.tds.modelo.persona.Persona;
import umu.tds.persistencia.BaseDatos;
import umu.tds.persistencia.PersistenciaException;
import umu.tds.modelo.categoria.Categoria;
import umu.tds.modelo.cuenta.Cuenta;

public class RepositorioGasto implements IRepositorio<Gasto, Long> {
	
	 private static RepositorioGasto instancia;
	 private Map<Long, Gasto> gastosAlmacenados = new LinkedHashMap<>();
	 
	 public static RepositorioGasto getInstancia() {
	        if (instancia == null) instancia = new RepositorioGasto();
	        return instancia;
	 }
	 
	 private RepositorioGasto() {}

	@Override
	public void add(Gasto gasto) {
		String sql=" INSERT INTO Gastos (cantidad,fecha,categoriaId,cuentaId,personaId,concepto) VALUES (?,?,?,?,?,?) ";
		Connection conexion=BaseDatos.getInstancia().getConexion();
		try (PreparedStatement pstmt = conexion.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)){
			
			completarStatement(pstmt, gasto);
			
			pstmt.executeUpdate();
			
			try (ResultSet rs = pstmt.getGeneratedKeys()) {
			    if (rs.next()) {
			        gasto.setId(rs.getLong(1));
			    }
			}
			
			this.gastosAlmacenados.putIfAbsent(gasto.getId(), gasto);
			
		} catch  (SQLException e) {
			e.printStackTrace();
			throw new PersistenciaException("Error al guardar Gasto");
		}
		
	}

	@Override
	public void update(Gasto g) {
		
		String sql = "UPDATE Gastos SET cantidad = ?, fecha = ?, categoriaId = ?, concepto = ? WHERE id = ?";
		Connection conexion=BaseDatos.getInstancia().getConexion();
		try (PreparedStatement pstmt = conexion.prepareStatement(sql)){
			
			pstmt.setFloat(1, g.getCantidad());
			pstmt.setObject(2, g.getFecha());
			pstmt.setString(3, g.getCategoria().getNombreCategoria());
			pstmt.setString(4, g.getConcepto());
			pstmt.setLong(5, g.getId());
			
			if (pstmt.executeUpdate() == 1) this.gastosAlmacenados.put(g.getId(), g);
			else throw new PersistenciaException("No se ha podido modificar el gasto");
			
			
			
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
		
	}

	@Override
	public void remove(Long id) {
		String sql = "DELETE FROM Gastos WHERE id = ?";
		Connection conexion=BaseDatos.getInstancia().getConexion();
		try (PreparedStatement pstmt = conexion.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)){
			
			pstmt.setLong(1, id);
			pstmt.executeUpdate();
			this.gastosAlmacenados.remove(id);
			
		} catch (SQLException e) { throw new PersistenciaException("Error al eliminar el Gasto con id: " + id);}
		
	}

	@Override
	public Optional<Gasto> get(Long id) {
		// TODO Auto-generated method stub
		return Optional.ofNullable(this.gastosAlmacenados.get(id));
	}

	@Override
	public List<Gasto> getAll() {
		return new ArrayList<>(this.gastosAlmacenados.values());
	}

	@Override
	public void cargar() {
		String sql = "SELECT id, cantidad, fecha, categoriaId, cuentaId, personaId, concepto FROM Gastos";
		Map<Long, Gasto> cargados = new LinkedHashMap<>();
		
		RepositorioCategoria repoCategoria = RepositorioCategoria.getInstancia();
		RepositorioCuenta repoCuenta = RepositorioCuenta.getInstancia();
		RepositorioPersona repoPersona = RepositorioPersona.getInstancia();
		
		Connection conexion = BaseDatos.getInstancia().getConexion();
		try (PreparedStatement pstmt = conexion.prepareStatement(sql);
				ResultSet rs = pstmt.executeQuery()) {
			
			while (rs.next()) {
				long id = rs.getLong("id");
				float cantidad = rs.getFloat("cantidad");
				LocalDate fecha = LocalDate.parse(rs.getString("fecha"));
				String categoriaId = rs.getString("categoriaId");
				Categoria cat = repoCategoria.get(categoriaId).orElseThrow(() -> new PersistenciaException("No se encontro una categoria con ese id"));
				long cuentaId = rs.getLong("cuentaId");
				Cuenta cuenta = repoCuenta.get(cuentaId).orElseThrow(() -> new PersistenciaException("No se encontro una cuenta con ese id"));
				String personaId = rs.getString("personaId");
				Persona persona = repoPersona.get(personaId).orElseThrow(() -> new PersistenciaException("No se encontro una persona con ese id"));
				String concepto = rs.getString("concepto");
								
				cargados.put(id, new Gasto(id, cantidad, persona, fecha, cuenta, cat, concepto));
			}
			
			this.gastosAlmacenados.putAll(cargados);
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
	private void completarStatement(PreparedStatement pstmt, Gasto g) throws SQLException {
		
		pstmt.setFloat(1, g.getCantidad());
		pstmt.setString(2, g.getFecha().toString());
		pstmt.setString(3, g.getCategoria().getNombreCategoria());
		pstmt.setLong(4, g.getCuenta().getId());
		pstmt.setString(5, g.getPersona().getNombre());
		pstmt.setString(6, g.getConcepto());
		
	}



}

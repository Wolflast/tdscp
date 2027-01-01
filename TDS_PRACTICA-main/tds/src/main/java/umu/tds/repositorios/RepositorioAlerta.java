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
import umu.tds.modelo.alerta.EstrategiaAlertaMensual;
import umu.tds.modelo.alerta.EstrategiaAlertaSemanal;
import umu.tds.modelo.alerta.TipoAlerta;
import umu.tds.modelo.categoria.Categoria;
import umu.tds.modelo.gasto.Gasto;
import umu.tds.persistencia.BaseDatos;
import umu.tds.persistencia.PersistenciaException;

public class RepositorioAlerta implements IRepositorio<Alerta, Long> {
	private static RepositorioAlerta instancia;

	private Map<Long, Alerta> alertasAlmacenadas = new LinkedHashMap<>();;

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

			completarStatement(pstmt, alerta);

			pstmt.executeUpdate();
			try (ResultSet rs = pstmt.getGeneratedKeys()) {
				if (rs.next()) {
					alerta.setId(rs.getLong(1));
				}
			}
			
			this.alertasAlmacenadas.putIfAbsent(alerta.getId(), alerta);
			
		} catch (SQLException e) {
			e.printStackTrace();
			throw new PersistenciaException("No se ha podido añadir la alerta");
		}


	}

	@Override
	public void update(Alerta entidad) {

		//Las alertas no se pueden modificar en principio
	}

	@Override
	public void remove(Long id) {
		String sql = "DELETE FROM Alertas WHERE id = ?";
		Connection conexion=BaseDatos.getInstancia().getConexion();
		try (PreparedStatement pstmt = conexion.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)){

			pstmt.setLong(1, id);
			pstmt.executeUpdate();
			this.alertasAlmacenadas.remove(id);

		} catch (SQLException e) { throw new PersistenciaException("Error al eliminar la alerta con id: " + id);}

	}

	@Override
	public Optional<Alerta> get(Long id) {
		
		return Optional.ofNullable(this.alertasAlmacenadas.get(id));
	}

	@Override
	public List<Alerta> getAll() {
		return new ArrayList<Alerta>(this.alertasAlmacenadas.values());
	}

	@Override
	public void cargar() {

		String sql = "SELECT id, limite, estrategia, categoriaId FROM Alertas";
		Map<Long, Alerta> cargados = new LinkedHashMap<>();

		RepositorioCategoria repoCategoria = RepositorioCategoria.getInstancia();

		Connection conexion = BaseDatos.getInstancia().getConexion();
		try (PreparedStatement pstmt = conexion.prepareStatement(sql);
				ResultSet rs = pstmt.executeQuery()) {

			while (rs.next()) {

				long id = rs.getLong("id");
				float limite = rs.getFloat("limite");
				EstrategiaAlerta estrategia = crearEstrategia(rs.getString("estrategia"));
				String categoriaId = rs.getString("categoriaId");

				Optional<Categoria> cat = repoCategoria.get(categoriaId);

				Alerta a = new Alerta(limite, estrategia, cat);
				a.setId(id);
				cargados.put(id, a);
			}
			
			this.alertasAlmacenadas.putAll(cargados);

		} catch (SQLException e) {
			
			throw new PersistenciaException("Error al cargar las alarmas");
		}
		
	}

	private void completarStatement(PreparedStatement pstmt, Alerta a) throws SQLException {

		pstmt.setFloat(1, a.getLimite());
		pstmt.setString(2, a.getEstrategia().getTipo().name());
		pstmt.setString(3, a.getCategoria().map(Categoria::getNombreCategoria).orElse(null));

	}

	private EstrategiaAlerta crearEstrategia(String tipoString) {

		TipoAlerta t = TipoAlerta.valueOf(tipoString);

		if (t == null) throw new PersistenciaException("No se ha podido determinar la estrategia");

		return switch (t) {

		case SEMANAL -> new EstrategiaAlertaSemanal();


		case MENSUAL -> new EstrategiaAlertaMensual();


		};
	}



}

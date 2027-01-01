package umu.tds.persistencia;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

import java.sql.DriverManager;


public class BaseDatos implements AutoCloseable {
	
	private static BaseDatos instancia;
	private static final String URL = "jdbc:sqlite:basedatos.db";
	private Connection conexion;
	
	@Override
	public void close() throws Exception {
		try {
			if (conexion!=null) {
				conexion.close();
				instancia=null;
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
	}
	
	private BaseDatos() {
		try {
			conexion = DriverManager.getConnection(URL);
			crearTablas();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	public static BaseDatos getInstancia() {
		if(instancia==null) {
			instancia=new BaseDatos();
		}
		return instancia;
	}
	
	public Connection getConexion() {
		return conexion;
	}
	
	private void crearTablas() throws SQLException{
		String sqlCategoria = """
		CREATE TABLE IF NOT EXISTS Categorias (
		nombre TEXT PRIMARY KEY
		);""";
		
		String sqlPersona = """
		CREATE TABLE IF NOT EXISTS Personas (
		nombre TEXT PRIMARY KEY
		);""";
		
		String sqlCuenta="""
		CREATE TABLE IF NOT EXISTS Cuentas (
		id INTEGER PRIMARY KEY AUTOINCREMENT,
		nombre TEXT NOT NULL,
		tipo TEXT NOT NULL
		);""";
		
		String sqlCuentaPersonas="""
		CREATE TABLE IF NOT EXISTS CuentaPersonas (
		cuentaId INTEGER NOT NULL,
		personaId TEXT NOT NULL,
		porcentaje REAL NOT NULL,
		PRIMARY KEY (cuentaId,personaId),
		FOREIGN KEY (cuentaId) REFERENCES Cuentas(id),
		FOREIGN KEY (personaId) REFERENCES Personas(nombre)
		);""";
		
		String sqlGastos="""
		CREATE TABLE IF NOT EXISTS Gastos (
		id INTEGER PRIMARY KEY AUTOINCREMENT,
		cantidad REAL NOT NULL,
		fecha DATETIME NOT NULL,
		categoriaId TEXT,
		cuentaId INTEGER,
		personaId TEXT,
		concepto TEXT,
		FOREIGN KEY (categoriaId) REFERENCES Categorias(nombre),
		FOREIGN KEY (cuentaId) REFERENCES Cuentas(id) ON DELETE CASCADE,
		FOREIGN KEY (personaId) REFERENCES Personas(nombre)
		);""";
		
		String sqlAlertas="""
		CREATE TABLE IF NOT EXISTS Alertas (
		id INTEGER PRIMARY KEY AUTOINCREMENT,
		limite REAL NOT NULL,
		estrategia TEXT NOT NULL,
		categoriaId TEXT,
		FOREIGN KEY (categoriaId) REFERENCES Categorias(nombre)
		);""";
		
		String sqlNotificaciones="""
		CREATE TABLE IF NOT EXISTS Notificaciones (
		id INTEGER PRIMARY KEY AUTOINCREMENT,
		mensaje TEXT NOT NULL,
		fecha DATETIME NOT NULL,
		alertaId INTEGER,
		FOREIGN KEY (alertaId) REFERENCES Alertas(id)
		);""";
		
		try (Statement stmt = conexion.createStatement()){
			stmt.execute("PRAGMA foreign_keys = ON");
			stmt.execute(sqlCategoria);
			stmt.execute(sqlPersona);
			stmt.execute(sqlCuenta);
			stmt.execute(sqlCuentaPersonas);
			stmt.execute(sqlGastos);
			stmt.execute(sqlAlertas);
			stmt.execute(sqlNotificaciones);
			
		}
		
		
	}
	

}

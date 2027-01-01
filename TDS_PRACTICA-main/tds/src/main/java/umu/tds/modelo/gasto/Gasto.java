package umu.tds.modelo.gasto;

import java.time.LocalDate;

import umu.tds.modelo.categoria.Categoria;
import umu.tds.modelo.cuenta.Cuenta;
import umu.tds.modelo.persona.Persona;

public class Gasto {
	
	private long id;
	private float cantidad;
	private Persona persona;
	private LocalDate fecha;
	private Cuenta cuenta;
	private Categoria categoria;
	private String concepto;
	
	
	public Gasto(float cantidad, Persona persona, LocalDate fecha, Cuenta cuenta, Categoria categoria, String concepto) {

		this.cantidad = cantidad;
		this.persona = persona;
		this.cuenta = cuenta;
		this.categoria = categoria;
		this.concepto = concepto;
		if (fecha == null) this.fecha = LocalDate.now();
		else this.fecha = fecha;
			
	}
	
	public Gasto(long id, float cantidad, Persona persona, LocalDate fecha, Cuenta cuenta, Categoria categoria, String concepto) {
		this(cantidad, persona, fecha, cuenta, categoria, concepto);
		this.id = id;
	}


	public long getId() {
		return id;
	}


	public void setId(long id) {
		this.id = id;
	}


	public float getCantidad() {
		return cantidad;
	}


	public void setCantidad(float cantidad) {
		this.cantidad = cantidad;
	}


	public Persona getPersona() {
		return persona;
	}


	public void setPersona(Persona persona) {
		this.persona = persona;
	}


	public LocalDate getFecha() {
		return fecha;
	}


	public void setFecha(LocalDate fecha) {
		this.fecha = fecha;
	}


	public Cuenta getCuenta() {
		return cuenta;
	}


	public void setCuenta(Cuenta cuenta) {
		this.cuenta = cuenta;
	}


	public Categoria getCategoria() {
		return categoria;
	}


	public void setCategoria(Categoria categoria) {
		this.categoria = categoria;
	}


	public String getConcepto() {
		return concepto;
	}


	public void setConcepto(String concepto) {
		this.concepto = concepto;
	}
	
	
	
	
	
}

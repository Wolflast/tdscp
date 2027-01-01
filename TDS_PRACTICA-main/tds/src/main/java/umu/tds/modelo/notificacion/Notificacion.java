package umu.tds.modelo.notificacion;

import java.time.LocalDate;

import umu.tds.modelo.alerta.Alerta;

public class Notificacion {
	
	private long id;
	private String mensaje;
	private Alerta alerta;
	private LocalDate fecha;
	
	public Notificacion(String mensaje, Alerta alerta) {
		this(mensaje, alerta, LocalDate.now());
	}
	
	public Notificacion(String mensaje, Alerta alerta, LocalDate fecha) {
		this.mensaje = mensaje;
		this.alerta = alerta;
		this.fecha = fecha;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getMensaje() {
		return mensaje;
	}

	public void setMensaje(String mensaje) {
		this.mensaje = mensaje;
	}

	public Alerta getAlerta() {
		return alerta;
	}

	public void setAlerta(Alerta alerta) {
		this.alerta = alerta;
	}

	public LocalDate getFecha() {
		return fecha;
	}

	public void setFecha(LocalDate fecha) {
		this.fecha = fecha;
	}
	
	public long getAlertaId() {
		return alerta.getId();
	}
	

}

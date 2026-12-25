package umu.tds.modelo.cuenta;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import umu.tds.modelo.gasto.Gasto;
import umu.tds.modelo.persona.Persona;

public abstract class Cuenta {
	
	private long id;
	private String nombreCuenta;
	private Map<Persona, Float> PorcentajesDeParticipantes;
	private TipoCuenta tipo;
	
	public Cuenta(String nombre, Map<Persona,Float> personas,TipoCuenta tipo) {
		
		if (nombre == null || nombre.isBlank()) throw new IllegalArgumentException("El nombre de la cuenta esta vacio");
		this.nombreCuenta = nombre;
		this.PorcentajesDeParticipantes = new HashMap<Persona,Float>();
		this.PorcentajesDeParticipantes.putAll(personas);
		this.tipo=tipo;
	}

	public long getId() {
		return id;
	}
	
	public void setId(long id) {
		this.id = id;
	}

	public String getNombreCuenta() {
		return nombreCuenta;
	}
	
	public TipoCuenta getTipo() {
		return tipo;
	}

	public Map<Persona, Float> getPorcentajesDeParticipantes() {
		return Collections.unmodifiableMap(PorcentajesDeParticipantes);
	}
	
	public Set<Persona> getPersonasCuenta() {
		return Collections.unmodifiableSet(this.PorcentajesDeParticipantes.keySet());
	}
	
	public float getSaldoPersona(Persona p, List<Gasto> gastosCuenta) {
		
		if (!this.PorcentajesDeParticipantes.containsKey(p)) throw new IllegalArgumentException("La persona no esta en la cuenta");
		
		return (float)(gastosCuenta.stream() //Cantidad pagada por la persona
				.filter(g -> g.getPersona().equals(p))
				.mapToDouble(Gasto::getCantidad)
				.sum() 
				- 
				gastosCuenta.stream() //Cantidad total que debe pagar
				.mapToDouble(Gasto::getCantidad)
				.sum() * (this.PorcentajesDeParticipantes.get(p) / 100f));
			
	}
	
	@Override
	public String toString() {
		return nombreCuenta;
	}

}

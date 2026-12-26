package umu.tds.modelo.cuenta;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import umu.tds.modelo.persona.Persona;

public class CuentaEquitativa extends Cuenta{

	public CuentaEquitativa(String nombre, List<Persona> personas) {
		super(nombre, repartoEquitativo(personas),TipoCuenta.EQUITATIVA);
		
	}
	
	private static Map<Persona,Float> repartoEquitativo(List<Persona> personas){
		
		if (personas.isEmpty()) throw new IllegalArgumentException("La cuenta debe tener al menos una persona");
		
		float porcentaje = 100f / personas.size();
		
		return personas.stream()
				.collect(Collectors.toMap(p -> p, p -> porcentaje));
		
	}

}

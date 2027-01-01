package umu.tds.modelo.cuenta;

import java.util.Map;

import umu.tds.modelo.persona.Persona;

public class CuentaPorcentajes extends Cuenta{

	public CuentaPorcentajes(String nombre, Map<Persona, Float> personas) {
		super(nombre, validarPorcentajes(personas),TipoCuenta.PORCENTAJES);
	}

	private static Map<Persona, Float> validarPorcentajes(Map<Persona, Float> personas) {
		
		float suma = (float)personas.values().stream()
				.mapToDouble(Float::doubleValue)
				.sum();
		
		if (Math.abs(suma - 100f) > 0.01f) throw new IllegalArgumentException("La suma de los porcentajes tiene que ser 100%");
		
		return personas;
	}

}

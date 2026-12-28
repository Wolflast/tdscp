package umu.tds.modelo.cuenta;

import java.util.List;
import java.util.Map;

import umu.tds.modelo.persona.Persona;

public class FactoriaCuentas {
	
	private FactoriaCuentas() {}

	public static Cuenta crearEquitativa(String nombre, List<Persona> personas) {
		return new CuentaEquitativa(nombre, personas);
	}

	public static Cuenta crearPorcentual(String nombre, Map<Persona, Float> porcentajes) {
		return new CuentaPorcentajes(nombre, porcentajes);
	}

}

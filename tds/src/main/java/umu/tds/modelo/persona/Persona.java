package umu.tds.modelo.persona;

import java.util.Objects;

public class Persona {
	
	private final String DNI;
	private final String nombre;
	
	public Persona(String nombre, String DNI) {
		this.nombre = nombre;
		this.DNI = DNI;
	}
	
	public Persona(String nombre) {
		this(nombre,"");
	}

	public String getDNI() {
		return DNI;
	}

	public String getNombre() {
		return nombre;
	}

	@Override
	public int hashCode() {
		return Objects.hash(DNI, nombre);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Persona other = (Persona) obj;
		return Objects.equals(DNI, other.DNI) && Objects.equals(nombre, other.nombre);
	}

	@Override
	public String toString() {
		return nombre;
	}
	
	
		

}

package umu.tds.modelo.categoria;

import java.util.Objects;

public class Categoria {
	
	private String nombreCategoria;
	
	public Categoria(String nombre) {
		
		this.nombreCategoria = nombre;
	}
	

	public String getNombreCategoria() {
		return nombreCategoria;
	}


	@Override
	public int hashCode() {
		return Objects.hash(nombreCategoria);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Categoria other = (Categoria) obj;
		return Objects.equals(nombreCategoria, other.nombreCategoria);
	}


	@Override
	public String toString() {
		return this.nombreCategoria;
	}
	
	
	
	
	
	

}

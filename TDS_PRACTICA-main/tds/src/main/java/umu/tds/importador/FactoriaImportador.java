package umu.tds.importador;

import java.nio.file.Path;

public class FactoriaImportador {
	
	private FactoriaImportador() {};
	
	public static IImportador crear(Path ruta) {
		String nombre=ruta.getFileName().toString().toLowerCase();
		
		if(nombre.endsWith(".csv")) {
			return new AdaptadorCSV();
		}
		
		throw new IllegalArgumentException("Formato no reconocido");
		
	}
}

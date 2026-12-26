package umu.tds.importador;

import java.nio.file.Path;


public interface IImportador {
	ResultadoImportacion importar(Path ruta);
}

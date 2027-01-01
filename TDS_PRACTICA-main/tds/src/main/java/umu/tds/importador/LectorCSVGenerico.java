package umu.tds.importador;
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class LectorCSVGenerico {
    private final String separador;

    public LectorCSVGenerico(String separador) {
        this.separador = separador;
    }

    public List<String[]> leerFilas(Path rutaArchivo, boolean saltarCabecera) throws IOException {
        List<String[]> filas = new ArrayList<>();

        try (BufferedReader br = Files.newBufferedReader(rutaArchivo, StandardCharsets.UTF_8)) {
            String linea;
            boolean esPrimeraLinea = true;

            while ((linea = br.readLine()) != null) {
                if (esPrimeraLinea && saltarCabecera) {
                    esPrimeraLinea = false;
                    continue;
                }
                esPrimeraLinea = false;

                if (linea.isBlank()) {
                    continue;
                }

                // Divide por el separador ignorando comas dentro de comillas dobles
                String regex = separador + "(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)";
                String[] columnas = linea.split(regex, -1);

                for (int i = 0; i < columnas.length; i++) {
                    columnas[i] = columnas[i].trim().replaceAll("^\"|\"$", "");
                }
                filas.add(columnas);
            }
        }
        return filas;
    }
}

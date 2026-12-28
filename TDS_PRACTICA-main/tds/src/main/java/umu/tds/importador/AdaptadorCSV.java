package umu.tds.importador;

import java.io.IOException;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import umu.tds.modelo.categoria.Categoria;
import umu.tds.modelo.cuenta.Cuenta;
import umu.tds.modelo.cuenta.CuentaEquitativa;
import umu.tds.modelo.gasto.Gasto;
import umu.tds.modelo.persona.Persona;
import umu.tds.repositorios.IRepositorio;

public class AdaptadorCSV implements IImportador {
	private LectorCSVGenerico lector;
	
	public AdaptadorCSV(){
		this.lector=new LectorCSVGenerico(",");
	}
	
	@Override
	public ResultadoImportacion importar(Path ruta) {
		Map<String, Persona> personasMap= new LinkedHashMap<>();
        Map<String, Categoria> categoriasMap= new LinkedHashMap<>();
        Map<String, Set<Persona>> cuentasPersonasMap= new LinkedHashMap<>();
    	Map<String, Cuenta> cuentasMap= new LinkedHashMap<>();
    	List<Gasto> gastos= new ArrayList<>();
        
        try {
        	List<String[]> datos = lector.leerFilas(ruta, true);
        	
        	for(String[] fila: datos) {
        		String nombreCuenta=fila[1].trim();
        		String categoria=fila[2].trim();
        		String pagador=fila[4].trim();
        		
        		//Crea persona
        		personasMap.computeIfAbsent(pagador, nombre -> new Persona(nombre));
        		
        		//Crea categorias
        		categoriasMap.computeIfAbsent(categoria, nombre -> new Categoria(nombre));
        		
        		//Añadimos las personas a la cuenta
        		cuentasPersonasMap.computeIfAbsent(nombreCuenta,k->new LinkedHashSet<>()).add(personasMap.get(pagador));
        	}
        	
        	//Creamos las cuentas
        	for(var entry: cuentasPersonasMap.entrySet()) {
        		Cuenta c= new CuentaEquitativa(entry.getKey(),new ArrayList<>(entry.getValue()));
        		cuentasMap.put(entry.getKey(), c);
        	}
        	
        	//Creamos los gastos
        	for(String[] fila: datos) {
        		LocalDate fecha=LocalDate.parse(fila[0].trim());
        		String nombreCuenta=fila[1].trim();
        		String categoria=fila[2].trim();
        		String concepto=fila[3].trim();
        		String pagador=fila[4].trim();
        		Float cantidad=Float.parseFloat(fila[5].trim());
        		
        		
        		//-1 en id porque aun no se guarda
        		Gasto gasto= new Gasto(-1,
        				cantidad,
        				personasMap.get(pagador),
        				fecha,
        				cuentasMap.get(nombreCuenta),
        				categoriasMap.get(categoria),
        				concepto
        				);
        		
        		gastos.add(gasto);
        		
        		
        	}
        	
        	//Retornamos la info leida
        	ResultadoImportacion resultado= new ResultadoImportacion(
                    new ArrayList<>(personasMap.values()),
                    new ArrayList<>(categoriasMap.values()),
                    new ArrayList<>(cuentasMap.values()),
                    gastos
            );
        	return resultado;


        }
        catch(IOException e) {
            e.printStackTrace();
        }
        
        
		return null;
	}

}

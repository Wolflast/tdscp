package umu.tds.importador;

import java.util.List;

import umu.tds.modelo.categoria.Categoria;
import umu.tds.modelo.cuenta.Cuenta;
import umu.tds.modelo.gasto.Gasto;
import umu.tds.modelo.persona.Persona;

public class ResultadoImportacion {
	private List<Persona> personas;
    private List<Categoria> categorias;
    private List<Cuenta> cuentas;
    private List<Gasto> gastos;
    
    public ResultadoImportacion(List<Persona> personas,List<Categoria> categorias,List<Cuenta> cuentas,List<Gasto> gastos) {
    	this.personas=personas;
    	this.categorias=categorias;
    	this.cuentas=cuentas;
    	this.gastos=gastos;
    }
    
    public List<Persona> getPersonas() {
    	return personas;
    }
    
    public List<Categoria> getCategorias(){
    	return categorias;
    }
    
    public List<Cuenta> getCuentas(){
    	return cuentas;    	
    }
    
    public List<Gasto> getGastos(){
    	return gastos;
    }
}

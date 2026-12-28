package umu.tds.modelo.filtro;

import java.util.List;

import umu.tds.modelo.gasto.Gasto;

public interface FiltroGastos {
	
	public List<Gasto> filtrar(List<Gasto> gastos);

}

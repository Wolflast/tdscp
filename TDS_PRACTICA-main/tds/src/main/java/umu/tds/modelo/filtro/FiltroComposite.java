package umu.tds.modelo.filtro;

import java.util.ArrayList;
import java.util.List;
import umu.tds.modelo.gasto.Gasto;

public class FiltroComposite implements FiltroGastos {

	private final List<FiltroGastos> filtros = new ArrayList<>();
	
	public void addFiltro(FiltroGastos f) {
		filtros.add(f);
	}
	
	public void removeFiltro(FiltroGastos f) {
		filtros.remove(f);
	}

	@Override
	public List<Gasto> filtrar(List<Gasto> gastos) {
		
		List<Gasto> resultado = new ArrayList<Gasto>(gastos);
		
		for (FiltroGastos f : filtros) {
			resultado = f.filtrar(resultado);
		}
		
		return resultado;
		
	}
	
	

}

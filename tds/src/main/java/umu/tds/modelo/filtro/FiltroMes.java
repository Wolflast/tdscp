package umu.tds.modelo.filtro;

import java.util.List;
import java.util.stream.Collectors;

import umu.tds.modelo.gasto.Gasto;

public class FiltroMes implements FiltroGastos {
	
	private final int mes;
	private final int anno;
	
	public FiltroMes(int mes, int anno) {
		this.mes = mes;
		this.anno = anno;
	}

	@Override
	public List<Gasto> filtrar(List<Gasto> gastos) {
		
		return gastos.stream()
				.filter(g -> g.getFecha().getMonthValue() == mes && g.getFecha().getYear() == anno)
				.collect(Collectors.toList());
	}

}

package umu.tds.modelo.filtro;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

import umu.tds.modelo.gasto.Gasto;

public class FiltroFechas implements FiltroGastos {
	
	private final LocalDate fechaInicio;
	private final LocalDate fechaFin;
	
	public FiltroFechas(LocalDate inicio, LocalDate fin) {
		this.fechaInicio = inicio;
		this.fechaFin = fin;
	}

	@Override
	public List<Gasto> filtrar(List<Gasto> gastos) {
		
		return gastos.stream()
				.filter(g -> !g.getFecha().isBefore(fechaInicio) && !g.getFecha().isAfter(fechaFin))
				.collect(Collectors.toList());
	}

}

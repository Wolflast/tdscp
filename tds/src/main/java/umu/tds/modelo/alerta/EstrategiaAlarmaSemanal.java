package umu.tds.modelo.alerta;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import umu.tds.modelo.gasto.Gasto;

public class EstrategiaAlarmaSemanal implements EstrategiaAlarma{
	
	private List<Gasto> gastos;
	private float limite;
	
	
	public EstrategiaAlarmaSemanal(List<Gasto> gastos, float limite) {
		this.gastos = new ArrayList<>(gastos);
		this.limite = limite;
	}
	
	public boolean superalimite() {
		return superalimite(gastos,limite);
	}

	@Override
	public boolean superalimite(List<Gasto> gastos, float limite) {
		LocalDate finalSemana = LocalDate.now();
		LocalDate principioSemana = finalSemana.minusDays(7);
		return gastos.stream()
				.filter(g -> !g.getFecha().isBefore(principioSemana) && !g.getFecha().isAfter(finalSemana))
				.mapToDouble(Gasto::getCantidad)
				.sum() > limite;
	}

	@Override
	public TipoAlerta getTipo() {
		return TipoAlerta.SEMANAL;
	}

}

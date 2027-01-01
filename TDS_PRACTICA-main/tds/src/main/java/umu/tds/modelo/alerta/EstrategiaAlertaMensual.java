package umu.tds.modelo.alerta;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import umu.tds.modelo.gasto.Gasto;

public class EstrategiaAlertaMensual implements EstrategiaAlerta {
/*	
	private List<Gasto> gastos;
	private float limite;
	
	
	public EstrategiaAlertaMensual(List<Gasto> gastos, float limite) {
		this.gastos = new ArrayList<>(gastos);
		this.limite = limite;
	}
	
	public boolean superalimite() {
		return superalimite(gastos,limite);
	}
*/
	@Override
	public boolean superalimite(List<Gasto> gastos, float limite) {
		LocalDate actual = LocalDate.now();
		return gastos.stream()
				.filter(g -> g.getFecha().getMonthValue() == actual.getMonthValue() && g.getFecha().getYear() == actual.getYear())
				.mapToDouble(Gasto::getCantidad)
				.sum() > limite;
	}

	@Override
	public TipoAlerta getTipo() {
		return TipoAlerta.MENSUAL;
	}

}

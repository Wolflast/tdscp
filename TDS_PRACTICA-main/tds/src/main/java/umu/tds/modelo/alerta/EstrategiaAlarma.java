package umu.tds.modelo.alerta;

import java.util.List;
import java.util.Optional;

import umu.tds.modelo.categoria.Categoria;
import umu.tds.modelo.gasto.Gasto;

public interface EstrategiaAlarma {
	
	public boolean superalimite(List<Gasto> gastos, float limite);
	TipoAlerta getTipo();

}

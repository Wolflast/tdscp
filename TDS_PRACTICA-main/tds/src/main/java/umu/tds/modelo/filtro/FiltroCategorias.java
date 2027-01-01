package umu.tds.modelo.filtro;

import java.util.List;
import java.util.stream.Collectors;

import umu.tds.modelo.categoria.Categoria;
import umu.tds.modelo.gasto.Gasto;

public class FiltroCategorias implements FiltroGastos {
	
	private final List<Categoria> categorias; 
	
	public FiltroCategorias(List<Categoria> categorias) {
		this.categorias = categorias;
	}

	@Override
	public List<Gasto> filtrar(List<Gasto> gastos) {
		
		return gastos.stream()
				.filter(g -> categorias.contains(g.getCategoria()))
				.collect(Collectors.toList());
	}

}

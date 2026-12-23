package umu.tds.modelo.alerta;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import umu.tds.modelo.categoria.Categoria;
import umu.tds.modelo.gasto.Gasto;

public class Alerta {
	
	private String id;
	float limite;
	EstrategiaAlarma estrategia;
	Optional<Categoria> categoria;
	
	public Alerta(float limite, EstrategiaAlarma estrategia) {
		this(limite, estrategia, null);
	}

	public Alerta(float limite, EstrategiaAlarma estrategia, Optional<Categoria> categoria) {
		this.limite = limite;
		this.estrategia = estrategia;
		this.categoria = categoria;
	}
	
	public boolean superaLimite(List<Gasto> gastos) {
		
		if (categoria == null) return estrategia.superalimite(gastos, limite);
		
		List<Gasto> filtradoCategoria = gastos.stream()
												.filter(g -> g.getCategoria().equals(categoria))
												.collect(Collectors.toList());
		
		return estrategia.superalimite(filtradoCategoria, limite);
	}

	public float getLimite() {
		return limite;
	}

	public void setLimite(float limite) {
		this.limite = limite;
	}

	public EstrategiaAlarma getEstrategia() {
		return estrategia;
	}

	public void setEstrategia(EstrategiaAlarma estrategia) {
		this.estrategia = estrategia;
	}

	public Optional<Categoria> getCategoria() {
		return categoria;
	}

	public void setCategoria(Optional<Categoria> categoria) {
		this.categoria = categoria;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}
	
	public String construirMensaje() {
		String textoCategoria = this.categoria.map(c -> " [" + c.getNombreCategoria() + "]").orElse(" [global]");
		return "Limite " + this.estrategia.getTipo().toString().toLowerCase() + textoCategoria + ": " + this.limite + " superado.";
	}
	
}

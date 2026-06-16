package it.maricazocco.myexe_springboot.models;

public abstract class Bevanda implements Consumazione {
	
	private String nome;
	private double prezzo;
	private double calorie;
	private TipoBevanda tipo;
	
	
	public Bevanda(String nome, double prezzo, double calorie, TipoBevanda tipo) {
		super();
		this.nome = nome;
		this.prezzo = prezzo;
		this.calorie = calorie;
		this.tipo = tipo;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public double getPrezzo() {
		return prezzo;
	}

	public void setPrezzo(double prezzo) {
		this.prezzo = prezzo;
	}

	public double getCalorie() {
		return calorie;
	}

	public void setCalorie(double calorie) {
		this.calorie = calorie;
	}

	public TipoBevanda getTipo() {
		return tipo;
	}

	public void setTipo(TipoBevanda tipo) {
		this.tipo = tipo;
	}

	@Override
	public String toString() {
		return nome + ": " + prezzo + " €, " + calorie + " kcal, " + tipo;
	}
	
	
	
}

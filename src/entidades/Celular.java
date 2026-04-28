package entidades;

public class Celular {
	private String marca;
	private String modelo;
	private int bateria;
	private double preco;
	
	public Celular(String marca, String modelo, int bateria, double preco) {
		this.marca = marca;
		this.modelo = modelo;
		this.bateria = bateria;
		this.preco = preco;
	}
	
	public Celular(String marca, String modelo, double preco) {
		this.marca = marca; 
		this.modelo = modelo;
		this.preco = preco;
		bateria = 100;
	}
	
	public String getMarca() {
		return marca;
	}
	
	public String getModelo() {
		return modelo;
	}
	
	public int getBateria() {
		return bateria;
	}
	
	public double getPreco() {
		return preco;
	}
	
	public void setPreco(double preco) {
		this.preco = preco;
	}
	
	public void carregar(int valor) {
		bateria += valor;
		
		if (bateria > 100) {
			bateria = 100;
		}
	}
	
	public void usarCelular(int valor) {
		bateria -= valor;
		
		if (bateria < 0) {
			bateria = 0;
		}
	}
	
	public String toString() {
		return "Marca: " + marca + ", Modelo: " + modelo + ", Bateria: " + bateria + ", Preço: " + preco;
	}
}

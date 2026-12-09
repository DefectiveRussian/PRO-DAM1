package Guitarras;

public class Guitarra {
	public enum Marca {Gibson, Stratocaster, Ibanez, Yamaha}
	static int stock = 0;
	String modelo;
	double precio;
	int numeroSerie;
	boolean disponible;
	private Marca marca1;

	public Guitarra() {
		this.modelo = "Desconocido";
		this.marca1 = Marca.Gibson;
		this.precio = 0;
		this.numeroSerie = 0;
		this.disponible = false;
		stock++;
	}

	public Guitarra(String model, Marca brand, double price, int numeroSerie, boolean avail) {
		this.modelo = model;
		this.marca1 = brand;
		this.precio = price;
		this.numeroSerie = numeroSerie;
		this.disponible = avail;
		stock++;
	}

	public void tocar() {
		System.out.printf("Soy una %s %s y sueno así de guay.\n", getMarca(), getModelo());
	}

	public void getInfo() {
		System.out.printf("Modelo: %s\nMarca: %s\nPrecio: %.2f Euros\nNúmero de serie: %d\nDisponible: %s\n", getModelo(), getMarca(), getPrecio(), getNumeroSerie(), estaDisponible());
	}

	public static int getStock() {
		return stock;
	}

	public static void setStock(int stock) {
		Guitarra.stock = stock;
	}

	public String getModelo() {
		return modelo;
	}

	public void setModelo(String modelo) {
		this.modelo = modelo;
	}

	public double getPrecio() {
		return precio;
	}

	public void setPrecio(double precio) {
		this.precio = precio;
	}

	public int getNumeroSerie() {
		return numeroSerie;
	}

	public void setNumeroSerie(int numeroSerie) {
		this.numeroSerie = numeroSerie;
	}

	public boolean estaDisponible() {
		return disponible;
	}

	public void setDisponible(boolean disponible) {
		this.disponible = disponible;
	}

	public Marca getMarca() {
		return marca1;
	}

	public void setMarca(Marca marca) {
		this.marca1 = marca;
	}
}

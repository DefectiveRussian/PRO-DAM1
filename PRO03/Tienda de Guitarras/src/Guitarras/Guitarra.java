package Guitarras;
public class Guitarra {
	public enum marca {Gibson, Stratocaster, Ibanez, Yamaha}
	static int stock = 0;
	String modelo;
	double precio;
	int numeroSerie;
	boolean disponible;

	public Guitarra() {
		this.modelo = "Desconocido";
		this.precio = 0;
		this.numeroSerie = 0;
		this.disponible = false;
	}

	public Guitarra(String model, double price, boolean avail) {
		this.modelo = model;
		this.precio = price;
		this.disponible = avail;
		stock++;
	}

	public static void getInfo() {

	}
}

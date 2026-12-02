package Guitarras;
public class Guitarra {
	public enum marca {Gibson, Stratocaster, Ibanez, Yamaha}
	static int stock = 0;
	String modelo;
	double precio;
	int numeroSerie;
	boolean disponible;
	private marca marca;

	public Guitarra() {
		this.modelo = "Desconocido";
		this.marca = marca.Gibson;
		this.precio = 0;
		this.numeroSerie = 0;
		this.disponible = false;
	}

	public Guitarra(String model, marca brand, double price, int numeroSerie, boolean avail) {
		this.modelo = model;
		this.marca = brand;
		this.precio = price;
		this.numeroSerie = numeroSerie;
		this.disponible = avail;
		stock++;
	}

	public void tocar(Guitarra objGuitarra) {
		System.out.printf("Soy una %s %s y sueno así de guay.", getMarca(), objGuitarra.modelo);
	}

	public void getInfo() {
		System.out.printf("Modelo: %s\nMarca: %s\nPrecio: %d Euros\nNúmero de serie: %d\nDisponible: %s", getModelo(), getMarca(), getPrecio(), getNumeroSerie(), isDisponible());
	}

	public boolean estaDisponible(Guitarra objGuitarra) {
		return objGuitarra.disponible;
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

	public boolean isDisponible() {
		return disponible;
	}

	public void setDisponible(boolean disponible) {
		this.disponible = disponible;
	}

	public marca getMarca() {
		return marca;
	}

	public void setMarca(marca marca) {
		this.marca = marca;
	}
	
}


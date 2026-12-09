package Guitarras;

public class Principal {
	public static void main(String[] args) {
		Guitarra git1 = new Guitarra();
		Guitarra git2 = new Guitarra("XD67", Guitarra.marca.Yamaha, 1000, 2222222, true);

		git1.setModelo("Grippy");
		git1.setPrecio(2000);
		git2.setPrecio(1200);
		git2.setMarca(Guitarra.marca.Stratocaster);
		System.out.printf("Stock: %d\n", Guitarra.getStock());
		System.out.println("Guitarra 1:");
		git1.getInfo();
		git1.tocar();
		System.out.println("Guitarra 2:");
		git2.getInfo();
		git2.tocar();
		System.out.println();
		System.out.printf(git1.estaDisponible() ? "%s %s está disponible\n" : "%s %s no está disponible\n", git1.getModelo(), git1.getMarca());
		System.out.printf(git2.estaDisponible() ? "%s %s está disponible\n" : "%s %s no está disponible\n", git2.getModelo(), git2.getMarca());
	}
}

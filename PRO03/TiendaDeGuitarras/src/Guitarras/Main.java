package Guitarras;

public class Main {
	public static void main(String[] args) {
		Guitarra git1 = new Guitarra();
		Guitarra git2 = new Guitarra("XD67", Guitarra.marca.Yamaha, 1000, 2222222, true);

		git1.getInfo();
		git2.getInfo();
		git2.tocar();
	}
}

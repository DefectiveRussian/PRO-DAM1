import java.util.InputMismatchException;
import java.util.Scanner;

public class Calc {
	public static void showMenu() {
		System.out.println("---------- Menu ----------");
		System.out.println("1. Elevar el número a la potencia de 10");
		System.out.println("2. Calcular el valor absoluto");
		System.out.println("3. Calcular la raíz cuadrada del número");
		System.out.println("4. Calcular el exponencial (el número elevado al número proporcionado)");
		System.out.println("5. Calcular el área de un circulo usando el número como radio");
		System.out.println("6. Redondear el número al entero más cercano");
		System.out.println("7. Salir del programa");
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		boolean loop = true;
		int opt;
		boolean correcto = false;
		double n = 0;

		while (correcto == false) {
			try {
				System.out.println("Introduzca su número deseado");
				n = sc.nextDouble();
				correcto = true;
			} catch (InputMismatchException e) {
				System.out.println("Error: Debe introducir un número");
				sc.next();
			}
		}

		while (loop) {
			try {
				showMenu();
				opt = sc.nextInt();
				switch (opt) {
					case 1:
						System.out.printf("Resultado: %.1f\n", Math.pow(n, 10));
						break;
					case 2:
						System.out.printf("Resultado: %.0f\n", Math.abs(n));
						break;
					case 3:
						if (n <= 0)
							throw new ArithmeticException("No se puede calcular raíz cuadrada de un número menor o igual a 0");
						System.out.printf("Resultado: %.2f\n", Math.sqrt(n));
						break;
					case 4:
						System.out.printf("Resultado: %d\n", Math.getExponent(n));
						break;
					case 5:
						if (n <= 0)
							throw new ArithmeticException("No se puede calcular raíz cuadrada de un círculo con un radio negativo");
						System.out.printf("Resultado: %f\n", (Math.PI * Math.pow(n, 2)));
						break;
					case 6:
						System.out.printf("Resultado: %d\n", Math.round(n));
						break;
					case 7:
						loop = false;
						sc.close();
						return;
					default:
						System.out.println("Error: Opción incorrecta");
						break;
				}
			} catch (InputMismatchException e) {
				System.out.println("Error: Debe introducir un número");
				opt = 0;
				sc.next();
			} catch (ArithmeticException e) {
				System.out.println("Error: " + e.getMessage());
			} catch (Exception e) {
				System.out.println("Error: " + e.getMessage());
			}
		}
	}
}

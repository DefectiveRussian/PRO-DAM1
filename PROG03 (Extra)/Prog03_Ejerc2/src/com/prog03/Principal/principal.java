package com.prog03.Principal;

import com.prog03.figuras.Rectangulo;

public class principal {
	public static void main(String[] args) {
		Rectangulo rect1 = new Rectangulo ();
		rect1.setHeight(80);
		rect1.setWidth(80);
		System.out.printf("%s\n", rect1.toString());
		System.out.printf("Area: %.2f\n", rect1.getArea());
		System.out.println(rect1.isCuadrado() ? "Es un cuadrado" : "Es un rectangulo");

		Rectangulo rect2 = new Rectangulo(50, 20);
		System.out.printf("%s\n", rect2.toString());
		System.out.printf("Area: %.2f\n", rect2.getArea());;
		System.out.println(rect2.isCuadrado() ? "Es un cuadrado" : "Es un rectangulo");
	}
}

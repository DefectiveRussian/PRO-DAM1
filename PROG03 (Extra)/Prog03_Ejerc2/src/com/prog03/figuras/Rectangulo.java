package com.prog03.figuras;

public class Rectangulo {
	float height;
	float width;

	public Rectangulo () {
		this.height = 0;
		this.width = 0;
	}

	public Rectangulo (int height, int width) {
		this.height = height;
		this.width = width;
	}

	public float getArea () {
		return (height * width);
	}

	public String toString () {
		return "Altura: " + height + " Ancho: " + width;
	}

	public boolean isCuadrado () {
		if (height == width)
			return true;
		else
			return false;
	}

	public float getHeight() {
		return height;
	}

	public void setHeight(int height) {
		this.height = height;
	}

	public float getWidth() {
		return width;
	}

	public void setWidth(int width) {
		this.width = width;
	}

	
}

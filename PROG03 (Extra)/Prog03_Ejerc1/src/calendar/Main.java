package calendar;

public class Main {
	public static void main(String[] args) {
		Fecha objFecha1 = new Fecha(Fecha.enumMes.Diciembre);
		System.out.println("Primer objeto de fecha (por defecto + cambios)");
		objFecha1.setDay(16);
		objFecha1.setYear(2026);
		System.out.println(objFecha1.toString());
		System.out.println(objFecha1.isSummer() ? "Es verano" : "No es verano");
		System.out.println();

		System.out.println("Segundo objeto de fecha (inicializado)");
		Fecha objFecha2 = new Fecha(24, Fecha.enumMes.Julio, 2000);
		System.out.println("Año del segundo objeto: " + objFecha2.getYear());
		System.out.println(objFecha2.toString());
		System.out.println(objFecha2.isSummer() ? "Es verano" : "No es verano");
	}
}

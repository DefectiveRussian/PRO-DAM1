package calendar;

public class Fecha {
	public enum enumMes {Enero, Febrero, Marzo, Abril, Mayo, Junio, Julio, Agosto, Septiempbre, Octubre, Noviembre, Diciembre}

	int day;
	int year;
	private enumMes month;

	Fecha (enumMes mes) {
		this.month = mes;
		this.day = 1;
		this.year = 1970;
	}

	Fecha (int dia, enumMes mes, int ano) {
		this.month = mes;
		this.day = dia;
		this.year = ano;
	}

	public boolean isSummer() {
		if (month.name() == "Junio" || month.name() == "Julio" || month.name() == "Agosto")
			return true;
		else
			return false;
	}

	public String toString() {
		return Integer.toString(day) + " de " + month.name() + " de " + Integer.toString(year);
	}

	public int getDay() {
		return day;
	}

	public void setDay(int day) {
		this.day = day;
	}

	public int getYear() {
		return year;
	}

	public void setYear(int year) {
		this.year = year;
	}

	public enumMes getMonth() {
		return month;
	}

	public void setMonth(enumMes month) {
		this.month = month;
	}
	
}

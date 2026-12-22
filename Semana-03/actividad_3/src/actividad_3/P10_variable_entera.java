package actividad_3;

public class P10_variable_entera {

	public static void main(String[] args) {
		
		int t = 3672;
		
		 int horas = t / 3600;
	     int minutos = (t % 3600) / 60;
	     int segundos = t % 60;
	     
	     System.out.println("Tiempo total: " + t + " segundos");
	     System.out.println("Horas: " + horas);
	     System.out.println("Minutos: " + minutos);
	     System.out.println("Segundos: " + segundos);

	}
}

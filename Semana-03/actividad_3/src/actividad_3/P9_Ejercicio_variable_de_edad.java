package actividad_3;

public class P9_Ejercicio_variable_de_edad {

	public static void main(String[] args) {
		
		int edad = 25;
        int nivelDeEstudios = 4;
        double ingresos = 20000;

        boolean Jasp = (edad <= 28 && nivelDeEstudios > 3)
                || (edad < 30 && ingresos > 28000);
        
        System.out.println("Edad: " + edad);
        System.out.println("Nivel de estudios: " + nivelDeEstudios);
        System.out.println("Ingresos: " + ingresos);
        System.out.println("Jasp: " + Jasp);
	}
}

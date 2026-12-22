package Actividad03;
import java.util.Scanner;
public class ejercicios_activ_03x09 {

	public static void main(String[] args) {
		
		Scanner teclado = new Scanner(System.in);
		
		  double persona1;
	        double persona2;
	        double persona3;
	        double total;
	        double porcentaje1;
	        double porcentaje2;
	        double porcentaje3;

	        System.out.print("Ingrese la inversion de la persona 1: ");
	        persona1 = teclado.nextDouble();

	        System.out.print("Ingrese la inversion de la persona 2: ");
	        persona2 = teclado.nextDouble();

	        System.out.print("Ingrese la inversion de la persona 3: ");
	        persona3 = teclado.nextDouble();

	        total = persona1 + persona2 + persona3;

	        porcentaje1 = (persona1 / total) * 100;
	        porcentaje2 = (persona2 / total) * 100;
	        porcentaje3 = (persona3 / total) * 100;

	        System.out.println("Porcentaje de la persona 1: " + porcentaje1 + "%");
	        System.out.println("Porcentaje de la persona 2: " + porcentaje2 + "%");
	        System.out.println("Porcentaje de la persona 3: " + porcentaje3 + "%");
	}
}

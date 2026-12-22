package Ejercicio_actividad3;
import java.util.Scanner;
public class ejercicio03x06 {

	  public static void main(String[] args) {
		   Scanner teclado = new Scanner(System.in);

	        System.out.print("Ingrese el día: ");
	        int dia = teclado.nextInt();

	        System.out.print("Ingrese el mes: ");
	        int mes = teclado.nextInt();

	        System.out.print("Ingrese el año: ");
	        int año = teclado.nextInt();

	        int aa = año % 100;

	        System.out.println("Fecha: " + dia + "/" + mes + "/" + aa);
	  }
}

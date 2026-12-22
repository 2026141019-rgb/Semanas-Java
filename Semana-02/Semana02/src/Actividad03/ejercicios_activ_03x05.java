package Actividad03;
import java.util.Scanner;
public class ejercicios_activ_03x05 {

	  public static void main(String[] args) {
		  
		  Scanner teclado = new Scanner(System.in);

	        double salario;
	        double incremento;
	        double nuevoSalario;

	        System.out.print("Ingrese el salario anterior: ");
	        salario = teclado.nextDouble();

	        incremento = salario * 0.25;

	        nuevoSalario = salario + incremento;

	        System.out.println("El nuevo salario es: " + nuevoSalario);

	  }
}

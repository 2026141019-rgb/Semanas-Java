package Actividad02;
import java.util.Scanner;
public class Actividad1x02 {
	
	public static void main(String[] args) {
		 Scanner teclado = new Scanner(System.in);

	        int A, B, C;

	        System.out.print("¿Número Entero A? ");
	        A = teclado.nextInt();

	        System.out.print("¿Número Entero B? ");
	        B = teclado.nextInt();

	        System.out.print("¿Número Entero C? ");
	        C = teclado.nextInt();

	        System.out.println();
	        System.out.println("NÚMEROS ENTEROS ALINEADOS POR LA DERECHA:");

	        System.out.printf("A = %5d%n", A);
	        System.out.printf("B = %5d%n", B);
	        System.out.printf("C = %5d%n", C);

	        System.out.println();
	        System.out.println("NÚMEROS ENTEROS ALINEADOS POR LA IZQUIERDA:");

	        System.out.printf("A = %-5d%n", A);
	        System.out.printf("B = %-5d%n", B);
	        System.out.printf("C = %-5d%n", C);

	        teclado.close();
	}

}

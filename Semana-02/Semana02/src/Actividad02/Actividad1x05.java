package Actividad02;
import java.util.Scanner;
public class Actividad1x05 {
	
	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);

        double A, B;

        System.out.print("¿Número Real A? ");
        A = teclado.nextDouble();

        System.out.print("¿Número Real B? ");
        B = teclado.nextDouble();

        System.out.println();

        System.out.println("NÚMEROS REALES CON 2 DÍGITOS DECIMALES:");
        System.out.printf("A = %.2f%n", A);
        System.out.printf("B = %.2f%n", B);

        System.out.println();
        System.out.println("NÚMEROS REALES CON 1 DÍGITO DECIMAL:");
        System.out.printf("A = %.1f%n", A);
        System.out.printf("B = %.1f%n", B);

        System.out.println();
        System.out.println("NÚMEROS REALES CON NINGÚN DÍGITO DECIMAL:");
        System.out.printf("A = %.0f%n", A);
        System.out.printf("B = %.0f%n", B);

        teclado.close();
	}

}

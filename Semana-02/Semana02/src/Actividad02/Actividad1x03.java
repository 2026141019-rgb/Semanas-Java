package Actividad02;
import java.util.Scanner;
public class Actividad1x03 {
	
    public static void main(String[] args) {
    	Scanner teclado = new Scanner(System.in);

        int A, B, auxiliar;

        System.out.print("¿Número Entero A? ");
        A = teclado.nextInt();

        System.out.print("¿Número Entero B? ");
        B = teclado.nextInt();

        System.out.println();
        System.out.println("ANTES DEL INTERCAMBIO:");
        System.out.println("A = " + A + " y B = " + B);

        // Intercambio de valores
        auxiliar = A;
        A = B;
        B = auxiliar;

        System.out.println();
        System.out.println("DESPUÉS DEL INTERCAMBIO:");
        System.out.println("A = " + A + " y B = " + B);

        teclado.close();
    }


}

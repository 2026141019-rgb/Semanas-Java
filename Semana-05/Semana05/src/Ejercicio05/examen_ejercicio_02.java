package Ejercicio05;
import java.util.Scanner;
public class examen_ejercicio_02 {

	static double factorial(int n) {
		 if (n <= 1)
	            return 1;
	        return n * factorial(n - 1);
	    }
    static double suma(int n) {
    	 if (n == 0)
             return 0;
    	 return suma(n - 1) + factorial(n) / factorial(n + 1);
	}
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.print("Ingrese n: ");
        int n = teclado.nextInt();
        System.out.println("Suma = " + suma(n));

    }
}


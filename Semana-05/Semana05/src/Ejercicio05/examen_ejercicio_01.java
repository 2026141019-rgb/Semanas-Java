package Ejercicio05;
import java.util.Scanner;
public class examen_ejercicio_01 {
	
	static double factorial(int num) {
        double f = 1;
        for (int i = 1; i <= num; i++) {
            f = f * i;
        }
        return f;
    }
	static double calcularSuma(int n) {
		double suma = 0;
		
		for (int i = 1; i <= n; i++) {
			suma = suma + factorial(i) / factorial(i + 1);
		
	}
		 return suma;

}
	 public static void main(String[] args) {
	        Scanner teclado = new Scanner(System.in);
	        System.out.print("Ingrese n: ");
	        int n = teclado.nextInt();
	        System.out.println("Suma = " + calcularSuma(n));
	     
	    }
	}

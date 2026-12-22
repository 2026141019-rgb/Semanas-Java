package Actividad_Casa;
import java.util.Scanner;
import java.util.Stack;
public class Actividad_PILAS_01x07 {

	 public static int ackermann(int m, int n) {

	        Stack<Integer> pila = new Stack<>();

	        pila.push(m);

	        while (!pila.isEmpty()) {

	            m = pila.pop();

	            if (m == 0) {
	                n = n + 1;
	            } 
	            else if (n == 0) {
	                n = 1;
	                pila.push(m - 1);
	            } 
	            else {
	                pila.push(m - 1);
	                pila.push(m);
	                n = n - 1;
	            }
	        }

	        return n;
	    }

	    public static void main(String[] args) {

	        Scanner teclado = new Scanner(System.in);

	        System.out.println("===== FUNCION DE ACKERMANN =====");

	        System.out.print("Ingrese el valor de m: ");
	        int m = teclado.nextInt();

	        System.out.print("Ingrese el valor de n: ");
	        int n = teclado.nextInt();

	        if (m < 0 || n < 0 || m > 3 || n > 10) {
	            System.out.println("Ingrese valores no negativos y pequeños.");
	        } else {
	            int resultado = ackermann(m, n);

	            System.out.println("\n===== RESULTADO =====");
	            System.out.println("A(" + m + ", " + n + ") = " + resultado);
	        }

	        teclado.close();
	    }
	}

package Ejercicio_actividad3;
import java.util.Scanner;
public class ejercicio03x10 {

	static int factorial(int n) {
		int f = 1;
		 for (int i = 1; i <= n; i++) {
	            f = f * i;
	        }

	        return f;
	    }
	 static int binomio(int n, int k) {
	        return factorial(n) / (factorial(k) * factorial(n - k));
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Ingrese n: ");
	        int n = sc.nextInt();

	        System.out.print("Ingrese k: ");
	        int k = sc.nextInt();

	        System.out.println("Coeficiente binomial: " + binomio(n, k));
	}
}

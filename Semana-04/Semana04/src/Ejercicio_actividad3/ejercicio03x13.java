package Ejercicio_actividad3;
import java.util.Scanner;
public class ejercicio03x13 {

	static double calcular(double x, int n) {
		  if (x >= 0) {
	            return x + Math.pow(x, n) / n
	                     - Math.pow(x, n + 2) / (n + 2);
	        } else {
	            return Math.pow(x, n + 1) / (n + 1)
	                     - Math.pow(x, n - 1) / (n - 1);
	        }
	    }
	   public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Ingrese x: ");
	        double x = sc.nextDouble();

	        System.out.print("Ingrese n: ");
	        int n = sc.nextInt();

	        System.out.println("Resultado: " + calcular(x, n));
	}
}

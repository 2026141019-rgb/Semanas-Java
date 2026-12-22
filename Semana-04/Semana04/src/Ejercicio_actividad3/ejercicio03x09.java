package Ejercicio_actividad3;
import java.util. Scanner;
public class ejercicio03x09 {

	static void cambiarBase(int n, int b) {
		  String resultado = "";

	        while (n > 0) {
	            int resto = n % b;
	            resultado = resto + resultado;
	            n = n / b;
	        }

	        System.out.println("Resultado: " + resultado);
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Ingrese n: ");
	        int n = sc.nextInt();

	        System.out.print("Ingrese la base: ");
	        int b = sc.nextInt();

	        cambiarBase(n, b);
	}
}

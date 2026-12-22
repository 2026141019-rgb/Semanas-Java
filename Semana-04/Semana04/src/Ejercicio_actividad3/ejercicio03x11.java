package Ejercicio_actividad3;
import java.util.Scanner;
public class ejercicio03x11 {

	static double potencia(double x, int n) {
	    double resultado = 1;

	    for (int i = 1; i <= n; i++) {
	        resultado = resultado * x;
	    }

	    return resultado;
	}
	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		System.out.print("Ingrese x: ");
		double x = teclado.nextDouble();
		
		System.out.print("Ingrese n: ");
		int n = teclado.nextInt();
		
		System.out.println("Resultado:" + potencia(x,n));
	}
}

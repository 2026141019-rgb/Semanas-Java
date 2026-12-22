package Ejercicio_actividad3;
import java.util.Scanner;
public class ejercicio03x12 {

	static double calcular(double x) {
		return 1 / (Math.pow(x, 5) * (Math.exp(1.43 * x) / x - 1));
	}
	public static void main(String [] args) {
		Scanner  teclado = new Scanner(System.in);

		  System.out.print("Ingrese x: ");
		  double x = teclado.nextDouble();
		  System.out.println("Resultado x: " + calcular (x));
	}
}

package Actividad01_Casa_Caracteres;
import java.util.Scanner;
public class Actividad01x03 {

	static boolean esSignoPuntuacion( char c) {
		return ".,;:-\"()[]{}!¡".indexOf(c) >= 0;
	}
	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		System.out.print(" ¿Carácter? ");
		char c = teclado.next().charAt(0);
		
		if (esSignoPuntuacion(c)) {
			System.out.print(" El carácter " + c + "es un signo de puntuación");
		} else {
			System.out.print(" El carácter " + c + " no es un signo de puntuación ");
		}
	}
}

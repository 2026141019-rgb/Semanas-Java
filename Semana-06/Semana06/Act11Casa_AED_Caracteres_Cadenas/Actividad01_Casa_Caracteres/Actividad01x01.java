package Actividad01_Casa_Caracteres;
import java.util.Scanner;
public class Actividad01x01 {

	static boolean esNumeroArabico(char c) {
		return c >= '0' && c <= '9';
	}
	public static void main(String [] args) {
		Scanner teclado = new Scanner(System.in);
		
		System.out.print(" ¿Carácter? ");
		char c = teclado.next().charAt(0);
		
		if (esNumeroArabico(c)) {
			System.out.println(" El carácter " + c + " es un número arábico ");
		}else {
			System.out.println(" El carácter " + c + " no es un número arábico ");
		}
		
	}
}

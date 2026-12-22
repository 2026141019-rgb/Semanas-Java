package Actividad01_Casa_Caracteres;
import java.util.Scanner;
public class Actividad01x02 {

	static boolean esLetraMayuscula(char c) {
		return (c >= 'A' && c <= 'Z')||
		"ÁÉÍÓÚÑ".indexOf(c) >= 0;
	}
	static boolean esLetraMinuscula(char c) {
		return (c >= 'a' && c <= 'z')||
		"áéíúóñ".indexOf(c) >= 0;
	}
	public static void main(String [] args) {
		Scanner teclado = new Scanner(System.in);
		
		System.out.print(" ¿Carácter? ");
		char c= teclado.next().charAt(0);
		
		if (esLetraMayuscula(c)) {
			System.out.println(" El caráter " + c + " es una letra mayuscula. ");
		} else if (esLetraMinuscula(c)) {
			System.out.println(" El carácter " + c + " es una letra minuscula. ");
		} else {
			System.out.println(" El carácter " + c + " no es una letrta ");
		}
	}
}

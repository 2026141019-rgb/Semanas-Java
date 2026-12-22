package Actividad01_Casa_Caracteres;
import java.util.Scanner;
public class Actividad01x04 {

	static boolean esLetra(char c) {
		return (c >= 'A' && c <= 'Z')||
			   (c >= 'a' && c <= 'z')||
				"ÁÉÍÓÚáéíóú".indexOf(c) >= 0;
				
	}
	static char convertirALetraMayuscula(char c) {
		if (esLetra(c)) {
			return Character.toUpperCase(c);
		}
		return c;
	}
	static char convertirALetraMinuscula(char c) {
		if (esLetra(c)) {
			return Character.toLowerCase(c);
		}
		return c;
	}
	  public static void main(String[] args) {
	        Scanner teclado = new Scanner(System.in);

	        System.out.print("¿Carácter? ");
	        char c = teclado.next().charAt(0);

	        if (esLetra(c)) {
	            System.out.println("El carácter " + c + " convertido a letra mayúscula es " + convertirALetraMayuscula(c) + ".");

	            System.out.println("El carácter " + c + " convertido a letra minúscula es " +  convertirALetraMinuscula(c) + ".");
	        } else {
	            System.out.println("Error: el carácter ingresado no es una letra.");
	        }
	    }
	}

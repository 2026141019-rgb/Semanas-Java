package Actividad02_Cadenas_De_Caracteres;
import java.util.Scanner;
public class Actividad02x01 {

	  static String leerFrase(String mensaje, int maximo, Scanner teclado) {
	        String frase;

	        do {
	            System.out.print(mensaje);
	            frase = teclado.nextLine();

	            if (frase.length() > maximo) {
	                System.out.println("La frase debe tener 60 caracteres como máximo.");
	            }
	        } while (frase.length() > maximo);

	        return frase;
	    }

	    static boolean esMayuscula(char c) {
	        return (c >= 'A' && c <= 'Z') || c == 'Ñ';
	    }

	    static boolean esMinuscula(char c) {
	        return (c >= 'a' && c <= 'z') || c == 'ñ';
	    }

	    public static void main(String[] args) {
	        Scanner teclado = new Scanner(System.in);

	        String frase = leerFrase("¿Frase? ", 60, teclado);
	        String mayusculas = "";
	        String minusculas = "";

	        for (int i = 0; i < frase.length(); i++) {
	            char c = frase.charAt(i);

	            if (esMayuscula(c)) {
	                mayusculas += c;
	            }

	            if (esMinuscula(c)) {
	                minusculas += c;
	            }
	        }

	        System.out.println("La frase tiene " + mayusculas.length()
	                + " letras mayúsculas.");
	        System.out.println("Letras Mayúsculas: " + mayusculas);

	        System.out.println("La frase tiene " + minusculas.length()
	                + " letras minúsculas.");
	        System.out.println("Letras Minúsculas: " + minusculas);

	        teclado.close();
	    
	}
}

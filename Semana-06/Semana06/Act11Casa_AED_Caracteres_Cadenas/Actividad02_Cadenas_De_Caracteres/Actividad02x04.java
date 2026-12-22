package Actividad02_Cadenas_De_Caracteres;
import java.util.Scanner;
public class Actividad02x04 {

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

	    public static void main(String[] args) {
	        Scanner teclado = new Scanner(System.in);

	        String frase = leerFrase("¿Frase? ", 60, teclado);
	        String pares = "";
	        String impares = "";

	        for (int i = 0; i < frase.length(); i++) {
	            if (i % 2 == 0) {
	                pares += frase.charAt(i);
	            } else {
	                impares += frase.charAt(i);
	            }
	        }

	        System.out.println("Caracteres en posiciones pares: " + pares);
	        System.out.println("Caracteres en posiciones impares: " + impares);

	    }
	}

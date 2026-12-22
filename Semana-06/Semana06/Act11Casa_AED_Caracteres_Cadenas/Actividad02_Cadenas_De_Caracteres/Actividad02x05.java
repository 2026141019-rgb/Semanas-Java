package Actividad02_Cadenas_De_Caracteres;
import java.util.Scanner;
public class Actividad02x05 {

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
	        int opcion;

	        do {
	            System.out.println("\n(0) Salir del programa.");
	            System.out.println("(1) Convertir la frase a mayúsculas.");
	            System.out.println("(2) Convertir la frase a minúsculas.");
	            System.out.print("¿Opción? ");
	            opcion = teclado.nextInt();
	            teclado.nextLine();

	            if (opcion == 1) {
	                String frase = leerFrase("¿Frase? ", 60, teclado);
	                System.out.println("Frase en Mayúsculas: " + frase.toUpperCase());

	            } else if (opcion == 2) {
	                String frase = leerFrase("¿Frase? ", 60, teclado);
	                System.out.println("Frase en Minúsculas: " + frase.toLowerCase());

	            } else if (opcion < 0 || opcion > 2) {
	                System.out.println("La opción de menú debe estar comprendida entre 0 y 2.");
	            }

	        } while (opcion != 0);

	        
	    }
}

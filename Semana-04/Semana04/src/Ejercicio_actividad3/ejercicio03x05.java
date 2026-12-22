package Ejercicio_actividad3;
import java.util.Scanner;
public class ejercicio03x05 {

	 static boolean palindromo(String texto) {
		 String invertido = "";

	        for (int i = texto.length() - 1; i >= 0; i--) {
	            invertido += texto.charAt(i);
	        }

	        return texto.equals(invertido);
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Ingrese un texto: ");
	        String texto = sc.nextLine();

	        if (palindromo(texto))
	            System.out.println("Es palíndromo");
	        else
	            System.out.println("No es palíndromo");
	 }
}

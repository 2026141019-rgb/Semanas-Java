package Actividad_Casa;
import java.util.Scanner;
import java.util.Stack;
public class Actividad_PILAS_01x06 {

	 public static void main(String[] args) {

	        Scanner teclado = new Scanner(System.in);
	        Stack<Character> pila = new Stack<>();

	        System.out.println("===== VERIFICAR PALINDROMO =====");

	        System.out.print("Ingrese una frase: ");
	        String frase = teclado.nextLine();

	        String texto = frase.toLowerCase().replace(" ", "");

	        for (int i = 0; i < texto.length(); i++) {
	            pila.push(texto.charAt(i));
	        }

	        String invertida = "";

	        while (!pila.isEmpty()) {
	            invertida += pila.pop();
	        }

	        if (texto.equals(invertida)) {
	            System.out.println("\nLa frase SI es un palindromo.");
	        } else {
	            System.out.println("\nLa frase NO es un palindromo.");
	        }

	        teclado.close();
	    }
	}
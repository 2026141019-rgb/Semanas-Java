package Actividad_Casa;
import java.util.Scanner;
import java.util.Stack;
public class Actividad_PILAS_01x02 {

	 public static boolean verificarSecuencia(String cadena) {

	        Stack<Character> pila = new Stack<>();

	        int separador = cadena.indexOf('&');

	        if (separador == -1 ||
	            cadena.indexOf('&', separador + 1) != -1) {
	            return false;
	        }

	        String x = cadena.substring(0, separador).trim();
	        String y = cadena.substring(separador + 1).trim();

	        if (x.length() != y.length()) {
	            return false;
	        }

	        for (int i = 0; i < x.length(); i++) {
	            pila.push(x.charAt(i));
	        }

	        for (int i = 0; i < y.length(); i++) {

	            if (pila.isEmpty() ||
	                pila.pop() != y.charAt(i)) {
	                return false;
	            }
	        }

	        return pila.isEmpty();
	    }

	    public static void main(String[] args) {

	        Scanner teclado = new Scanner(System.in);

	        System.out.println("===== VERIFICAR SECUENCIA =====");

	        System.out.print("Ingrese una secuencia (X & Y): ");
	        String cadena = teclado.nextLine();

	        if (verificarSecuencia(cadena)) {
	            System.out.println("RESULTADO: La secuencia es CORRECTA.");
	        } else {
	            System.out.println("RESULTADO: La secuencia es INCORRECTA.");
	        }

	        teclado.close();
	    }
	}

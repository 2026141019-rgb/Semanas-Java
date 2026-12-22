package Actividad_Casa;
import java.util.Scanner;
import java.util.Stack;
public class Actividad_PILAS_01x05 {

	  public static void main(String[] args) {

	        Scanner entrada = new Scanner(System.in);
	        Stack<Character> pila = new Stack<>();

	        System.out.println("VERIFICAR EQUILIBRIO DE SIGNOS");
	        System.out.print("Ingrese una expresion: ");

	        String expresion = entrada.nextLine();

	        boolean equilibrado = true;

	        for (int i = 0; i < expresion.length(); i++) {

	            char caracter = expresion.charAt(i);

	            if (caracter == '(' || caracter == '{' || caracter == '[') {

	                pila.push(caracter);

	            }

	            else if (caracter == ')' || caracter == '}' || caracter == ']') {

	                if (pila.isEmpty()) {
	                    equilibrado = false;
	                    break;
	                }

	                char ultimo = pila.pop();

	                if ((caracter == ')' && ultimo != '(') ||
	                    (caracter == '}' && ultimo != '{') ||
	                    (caracter == ']' && ultimo != '[')) {

	                    equilibrado = false;
	                    break;
	                }
	            }
	        }

	        if (!pila.isEmpty()) {
	            equilibrado = false;
	        }

	        if (equilibrado) {
	            System.out.println("La expresion esta equilibrada.");
	        } else {
	            System.out.println("La expresion NO esta equilibrada.");
	        }

	        entrada.close();
	    }
	}
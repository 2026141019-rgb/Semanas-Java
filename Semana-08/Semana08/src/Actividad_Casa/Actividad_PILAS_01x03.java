package Actividad_Casa;
import java.util.Scanner;
import java.util.Stack;
public class Actividad_PILAS_01x03 {
	
	 public static boolean verificarExpresion(String expresion) {

	        Stack<Character> pila = new Stack<>();

	        for (int i = 0; i < expresion.length(); i++) {

	            char caracter = expresion.charAt(i);

	            if (caracter == '(' || caracter == '[' || caracter == '{') {

	                pila.push(caracter);

	            }

	            else if (caracter == ')' || caracter == ']' || caracter == '}') {

	                if (pila.isEmpty()) {
	                    return false;
	                }

	                char ultimo = pila.pop();

	                if (caracter == ')' && ultimo != '(') {
	                    return false;
	                }

	                if (caracter == ']' && ultimo != '[') {
	                    return false;
	                }

	                if (caracter == '}' && ultimo != '{') {
	                    return false;
	                }
	            }
	        }

	        return pila.isEmpty();
	    }

	    public static void main(String[] args) {

	        Scanner teclado = new Scanner(System.in);

	        System.out.println("===== VERIFICAR EXPRESION =====");

	        System.out.print("Ingrese una expresion: ");
	        String expresion = teclado.nextLine();

	        if (verificarExpresion(expresion)) {

	            System.out.println("RESULTADO: EXPRESION EQUILIBRADA.");

	        } else {

	            System.out.println("RESULTADO: EXPRESION NO EQUILIBRADA.");

	        }

	        teclado.close();
	    }
	}
package Actividad_Casa;
import java.util.Stack;
import java.util.Scanner;
public class Actividad_PILAS_01x04 {

	public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);
        Stack<Character> pila = new Stack<>();

        System.out.print("Ingrese la secuencia: ");
        String cadena = entrada.nextLine();

        boolean separador = false;
        boolean correcto = true;

        for (int i = 0; i < cadena.length(); i++) {

            char caracter = cadena.charAt(i);

            if (caracter == '&') {
                separador = true;
            } 
            else if (!separador) {
                if (caracter != ' ') {
                    pila.push(caracter);
                }
            } 
            else if (caracter != ' ') {

                if (pila.isEmpty() || pila.pop() != caracter) {
                    correcto = false;
                    break;
                }
            }
        }

        if (!pila.isEmpty()) {
            correcto = false;
        }

        if (!separador) {
            correcto = false;
        }

        if (correcto) {
            System.out.println("La secuencia es correcta.");
        } else {
            System.out.println("La secuencia es incorrecta.");
        }

        entrada.close();
    }
}

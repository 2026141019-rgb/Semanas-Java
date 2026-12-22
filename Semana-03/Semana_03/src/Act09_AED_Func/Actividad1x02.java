package Act09_AED_Func;
import java.util.Scanner;
public class Actividad1x02 {
	// Función para saber si un número es par
    public static boolean esPar(int numero) {
    	 return numero % 2 == 0;
    }

    // Función para saber si un número es múltiplo
    public static boolean esMultiplo(int dividendo, int divisor) {
        return dividendo % divisor == 0;
    }

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        System.out.println("Números Pares entre 1 y 20:");

        for (int numero = 1; numero <= 20; numero++) {

            if (esPar(numero)) {
                System.out.print(numero + " ");
            }
        }

        System.out.println();

        System.out.println("Números Múltiplos de 3 entre 1 y 20:");

        for (int numero = 1; numero <= 20; numero++) {

            if (esMultiplo(numero, 3)) {
                System.out.print(numero + " ");
            }
        }

        System.out.println();

        System.out.println("Números Múltiplos de 5 entre 1 y 20:");

        for (int numero = 1; numero <= 20; numero++) {

            if (esMultiplo(numero, 5)) {
                System.out.print(numero + " ");
            }
        }

        System.out.println();
    }
}

package Act09_AED_Func;
import java.util.Scanner;
public class Actividad1x05 {
	   // Función para mostrar y contar los divisores
    public static int contarNumeroDivisores(int numero) {
    	int cantidad = 0;

        System.out.println("Divisores del número " + numero + ":");

        for (int i = 1; i <= numero; i++) {

            if (numero % i == 0) {
                System.out.print(i + " ");
                cantidad++;
            }
        }

        System.out.println();

        return cantidad;
    }

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int numero;

        do {

            System.out.print("¿Número (0 para salir)? ");
            numero = teclado.nextInt();

            if (numero > 0) {

                int cantidad = contarNumeroDivisores(numero);

                System.out.println("El número " + numero
                        + " tiene " + cantidad + " divisores.");
            }

        } while (numero > 0);
    }
}

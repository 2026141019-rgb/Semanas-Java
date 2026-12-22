package Actividad02_Cadenas_De_Caracteres;
import java.util.Scanner;

public class Actividad02x07 {

    static String leerFrase(String mensaje, int minimo, int maximo, Scanner teclado) {
        String frase;

        do {
            System.out.print(mensaje);
            frase = teclado.nextLine();

            if (frase.length() < minimo) {
                System.out.println("La frase debe tener 10 caracteres como mínimo.");
            }

            if (frase.length() > maximo) {
                System.out.println("La frase debe tener 40 caracteres como máximo.");
            }

        } while (frase.length() < minimo || frase.length() > maximo);

        return frase;
    }

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        String frase = leerFrase("¿Frase? ", 10, 40, teclado);
        String rotacion;

        System.out.println("\nRotaciones hacia la derecha:");
        rotacion = frase;

        for (int i = 0; i < frase.length(); i++) {
            System.out.println(rotacion);

            rotacion = rotacion.charAt(rotacion.length() - 1)
                    + rotacion.substring(0, rotacion.length() - 1);
        }

        System.out.println("\nRotaciones hacia la izquierda:");
        rotacion = frase;

        for (int i = 0; i < frase.length(); i++) {
            System.out.println(rotacion);

            rotacion = rotacion.substring(1) + rotacion.charAt(0);
        }

    }
}

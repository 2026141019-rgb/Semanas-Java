package Actividad02_Cadenas_De_Caracteres;
import java.util.Scanner;
public class Actividad02x10 {

    static String leerFrase(String mensaje, int minimo, int maximo,
                            Scanner teclado) {
        String frase;

        do {
            System.out.print(mensaje);
            frase = teclado.nextLine();

            if (frase.length() < minimo) {
                System.out.println("La frase debe tener 10 caracteres como mínimo.");
            }

            if (frase.length() > maximo) {
                System.out.println("La frase debe tener 60 caracteres como máximo.");
            }

        } while (frase.length() < minimo || frase.length() > maximo);

        return frase;
    }

    static int contarEspacios(String frase) {
        int espacios = 0;

        for (int i = 0; i < frase.length(); i++) {
            if (frase.charAt(i) == ' ') {
                espacios++;
            }
        }

        return espacios;
    }

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        String frase = leerFrase("¿Frase? ", 10, 60, teclado);

        int palabras = frase.trim().split(" +").length;

        System.out.println("La frase tiene " + palabras + " palabras.");

    }
}

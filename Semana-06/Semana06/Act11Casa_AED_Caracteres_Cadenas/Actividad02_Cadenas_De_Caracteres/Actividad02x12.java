package Actividad02_Cadenas_De_Caracteres;
import java.util.Scanner;
public class Actividad02x12 {

    static String leerFrase(String mensaje, int minimo, int maximo, Scanner teclado) {
        String frase;

        do {
            System.out.print(mensaje);
            frase = teclado.nextLine();

            if (frase.length() < minimo) {
                System.out.println("La frase debe tener " + minimo + " caracteres como mínimo.");
            }

            if (frase.length() > maximo) {
                System.out.println("La frase debe tener " + maximo + " caracteres como máximo.");
            }

        } while (frase.length() < minimo || frase.length() > maximo);

        return frase;
    }

    static String invertirFrase(String frase) {
        String[] palabras = frase.split(" ");
        String invertida = "";

        for (int i = palabras.length - 1; i >= 0; i--) {
            invertida += palabras[i] + " ";
        }

        return invertida.trim();
    }

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        String frase = leerFrase("¿Frase? ", 10, 60, teclado);

        System.out.println("Frase Invertida: " + invertirFrase(frase));

    }
}
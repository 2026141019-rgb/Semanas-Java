package Actividad02_Cadenas_De_Caracteres;
import java.util.Scanner;
public class Actividad02x03 {

	static String leerFrase(String mensaje, int maximo, Scanner teclado) {
        String frase;

        do {
            System.out.print(mensaje);
            frase = teclado.nextLine();

            if (frase.length() > maximo) {
                System.out.println("La frase debe tener 60 caracteres como máximo.");
            }
        } while (frase.length() > maximo);

        return frase;
    }

    static boolean esVocal(char c) {
        return "AEIOUaeiou".indexOf(c) >= 0;
    }

    static boolean esConsonante(char c) {
        return "BCDFGHJKLMNÑPQRSTVWXYZbcdfghjklmnñpqrstvwxyz".indexOf(c) >= 0;
    }

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        String frase = leerFrase("¿Frase? ", 60, teclado);
        String vocales = "";
        String consonantes = "";

        for (int i = 0; i < frase.length(); i++) {
            char c = frase.charAt(i);

            if (esVocal(c)) {
                vocales += c;
            }

            if (esConsonante(c)) {
                consonantes += c;
            }
        }

        System.out.println("La frase tiene " + vocales.length()
                + " letras vocales.");
        System.out.println("Letras Vocales: " + vocales);

        System.out.println("La frase tiene " + consonantes.length()
                + " letras consonantes.");
        System.out.println("Letras Consonantes: " + consonantes);

    }
}


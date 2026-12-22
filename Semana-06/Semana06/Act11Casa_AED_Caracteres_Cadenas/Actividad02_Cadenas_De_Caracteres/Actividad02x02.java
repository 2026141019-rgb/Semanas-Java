package Actividad02_Cadenas_De_Caracteres;
import java.util.Scanner;
public class Actividad02x02 {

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

    static boolean esSignoPuntuacion(char c) {
        return ".,;:-\"()[]{}¿?¡!".indexOf(c) >= 0;
    }

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        String frase = leerFrase("¿Frase? ", 60, teclado);
        String signos = "";

        for (int i = 0; i < frase.length(); i++) {
            char c = frase.charAt(i);

            if (esSignoPuntuacion(c)) {
                signos += c;
            }
        }

        System.out.println("La frase tiene " + signos.length()
                + " signos de puntuación.");
        System.out.println("Signos de puntuación: " + signos);

    }
}
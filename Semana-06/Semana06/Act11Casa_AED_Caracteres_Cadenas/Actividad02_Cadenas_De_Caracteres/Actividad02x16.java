package Actividad02_Cadenas_De_Caracteres;
import java.util.Scanner;

public class Actividad02x16 {

    public static String leerPalabraEnMayusculas(String mensaje, Scanner sc) {
        String palabra;
        String letras = "ABCDEFGHIJKLMNÑOPQRSTUVWXYZ";

        do {
            System.out.print(mensaje);
            palabra = sc.nextLine();

            boolean valida = !palabra.isEmpty();

            for (int i = 0; i < palabra.length(); i++) {
                if (letras.indexOf(palabra.charAt(i)) == -1) {
                    valida = false;
                    break;
                }
            }

            if (!valida) {
                System.out.println("La palabra debe contener solo letras mayusculas.");
                System.out.println("No se permiten espacios ni otros caracteres.");
            } else {
                return palabra;
            }

        } while (true);
    }

    public static int contarApariciones(char letra, String palabra) {
        int contador = 0;

        for (int i = 0; i < palabra.length(); i++) {
            if (palabra.charAt(i) == letra) {
                contador++;
            }
        }

        return contador;
    }

    public static boolean sonAnagramas(String palabra1, String palabra2) {
        if (palabra1.length() != palabra2.length()) {
            return false;
        }

        for (int i = 0; i < palabra1.length(); i++) {
            char letra = palabra1.charAt(i);

            if (contarApariciones(letra, palabra1)
                    != contarApariciones(letra, palabra2)) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String palabra1 = leerPalabraEnMayusculas("¿Palabra 1? ", sc);
        String palabra2 = leerPalabraEnMayusculas("¿Palabra 2? ", sc);

        if (sonAnagramas(palabra1, palabra2)) {
            System.out.println("Las palabras " + palabra1 + " y "
                    + palabra2 + " son anagramas.");
        } else {
            System.out.println("Las palabras " + palabra1 + " y "
                    + palabra2 + " no son anagramas.");
        }

    }
}
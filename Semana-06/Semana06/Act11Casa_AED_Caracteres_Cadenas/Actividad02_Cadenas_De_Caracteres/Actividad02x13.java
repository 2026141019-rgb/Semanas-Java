package Actividad02_Cadenas_De_Caracteres;

import java.util.Scanner;

public class Actividad02x13 {

    static String leerFraseEnMayusculas(String mensaje, Scanner teclado) {
        String frase;
        boolean valida;

        do {
            System.out.print(mensaje);
            frase = teclado.nextLine();
            valida = true;

            for (int i = 0; i < frase.length(); i++) {
                char c = frase.charAt(i);

                if ("abcdefghijklmnñopqrstuvwxyzáéíóú".indexOf(c) >= 0) {
                    valida = false;
                }
            }

            if (!valida) {
                System.out.println("La frase no debe contener ninguna letra minúscula.");
            }

        } while (!valida);

        return frase;
    }

    static int contarApariciones(char letra, String frase) {
        int contador = 0;

        for (int i = 0; i < frase.length(); i++) {
            if (frase.charAt(i) == letra) {
                contador++;
            }
        }

        return contador;
    }

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        String frase = leerFraseEnMayusculas("¿Frase? ", teclado);
        String letras = "ABCDEFGHIJKLMNÑOPQRSTUVWXYZÁÉÍÓÚ";
        int distintas = 0;

        for (int i = 0; i < letras.length(); i++) {
            char letra = letras.charAt(i);

            if (contarApariciones(letra, frase) > 0) {
                distintas++;
            }
        }

        System.out.println("La frase tiene " + distintas + " letras distintas:");

        for (int i = 0; i < letras.length(); i++) {
            char letra = letras.charAt(i);
            int cantidad = contarApariciones(letra, frase);

            if (cantidad > 0) {
                System.out.println("La letra " + letra + " aparece "
                        + cantidad + (cantidad == 1 ? " vez." : " veces."));
            }
        }

    }
}

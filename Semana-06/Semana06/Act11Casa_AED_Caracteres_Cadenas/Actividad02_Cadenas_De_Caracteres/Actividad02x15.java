package Actividad02_Cadenas_De_Caracteres;
import java.util.Scanner;
public class Actividad02x15 {

    public static String leerFraseEnMayusculas(String mensaje, Scanner sc) {
        String frase;

        do {
            System.out.print(mensaje);
            frase = sc.nextLine();

            boolean valida = true;

            for (int i = 0; i < frase.length(); i++) {
                if (Character.isLowerCase(frase.charAt(i))) {
                    valida = false;
                    break;
                }
            }

            if (!valida) {
                System.out.println("La frase no debe contener ninguna letra minuscula.");
            } else {
                return frase;
            }

        } while (true);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String frase = leerFraseEnMayusculas("¿Frase? ", sc);
        String vocales = "AEIOU";
        int mayor = 0;

        for (int i = 0; i < vocales.length(); i++) {
            int contador = 0;

            for (int j = 0; j < frase.length(); j++) {
                if (frase.charAt(j) == vocales.charAt(i)) {
                    contador++;
                }
            }

            if (contador > mayor) {
                mayor = contador;
            }
        }

        System.out.print("Letras Vocales con mas Apariciones: ");

        for (int i = 0; i < vocales.length(); i++) {
            int contador = 0;

            for (int j = 0; j < frase.length(); j++) {
                if (frase.charAt(j) == vocales.charAt(i)) {
                    contador++;
                }
            }

            if (contador == mayor && mayor > 0) {
                System.out.print(vocales.charAt(i) + " ");
            }
        }

        System.out.println();
        System.out.println("Numero de Apariciones: " + mayor);

    }
}
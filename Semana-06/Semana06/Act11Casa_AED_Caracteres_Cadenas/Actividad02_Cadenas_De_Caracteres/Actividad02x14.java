package Actividad02_Cadenas_De_Caracteres;
import java.util.Scanner;
public class Actividad02x14 {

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
                System.out.println("Error: escribe la frase en mayusculas.");
            } else {
                return frase;
            }

        } while (true);
    }

    public static int contarApariciones(String doble, String frase) {
        int contador = 0;

        for (int i = 0; i < frase.length() - 1; i++) {
            if (frase.substring(i, i + 2).equals(doble)) {
                contador++;
            }
        }

        return contador;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String frase = leerFraseEnMayusculas(
            "Ingrese una frase en mayusculas: ", sc);

        String letras = "ABCDEFGHIJKLMNÑOPQRSTUVWXYZÁÉÍÓÚ";
        int distintas = 0;

        for (int i = 0; i < letras.length(); i++) {
            String doble = "" + letras.charAt(i) + letras.charAt(i);

            if (contarApariciones(doble, frase) > 0) {
            	distintas++;
            }
        }

        System.out.println("La frase tiene " + distintas + " letras dobles distintas:");

        for (int i = 0; i < letras.length(); i++) {
            String doble = "" + letras.charAt(i) + letras.charAt(i);
            int cantidad = contarApariciones(doble, frase);

            if (cantidad > 0) {
                System.out.println("La letra doble " + doble + " aparece " + cantidad + (cantidad == 1 ? " vez." : " veces."));
            }
        }

    }
}
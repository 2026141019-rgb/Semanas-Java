package Actividad03_Casa_Cadenas_De_Caracteres2;
import java.util.Scanner;
public class Actividad03x03 {

    public static boolean tieneFormatoValido(String codigo) {
        if (codigo.length() != 11 || codigo.charAt(6) != '-') {
            return false;
        }

        String consonantes = "BCDFGHJKLMNPQRSTVWXYZ";

        for (int i = 0; i < 6; i++) {
            if (consonantes.indexOf(codigo.charAt(i)) == -1) {
                return false;
            }
        }

        for (int i = 7; i < 11; i++) {
            if (!Character.isDigit(codigo.charAt(i))) {
                return false;
            }
        }

        return true;
    }

    public static boolean tieneContenidoValido(String codigo) {
        String inicio = codigo.substring(0, 3);
        String finalLetras = codigo.substring(4, 6);

        if (!inicio.equals("ZRG") && !inicio.equals("HSC")
                && !inicio.equals("TRL")) {
            return false;
        }

        if (!finalLetras.equals("PQ") && !finalLetras.equals("MD")
                && !finalLetras.equals("GR")) {
            return false;
        }

        int suma = 0;

        for (int i = 7; i < 11; i++) {
            suma += Character.getNumericValue(codigo.charAt(i));
        }

        return suma >= 20;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int validos = 0;
        int invalidos = 0;

        for (int i = 1; i <= 10; i++) {
            System.out.print("¿Codigo de Caracteres " + i + "? ");
            String codigo = sc.nextLine();

            if (!tieneFormatoValido(codigo)) {
                System.out.println("El formato del Codigo de Caracteres no es valido.");
                invalidos++;
            } else if (!tieneContenidoValido(codigo)) {
                System.out.println("El contenido del Codigo de Caracteres no es valido.");
                invalidos++;
            } else {
                System.out.println("El Codigo de Caracteres es valido.");
                validos++;
            }
        }

        System.out.println("\nCodigos validos: " + validos);
        System.out.println("Codigos invalidos: " + invalidos);

        sc.close();
    }
}
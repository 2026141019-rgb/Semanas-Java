package Actividad02_Cadenas_De_Caracteres;
import java.util.Scanner;

public class Actividad02x09 {

    static String leerNombreCompletoConTresPalabras(
            String mensaje, Scanner teclado) {

        String nombre;

        do {
            System.out.print(mensaje);
            nombre = teclado.nextLine();

            if (nombre.split(" ", -1).length != 3
                    || nombre.startsWith(" ")
                    || nombre.endsWith(" ")
                    || nombre.contains("  ")) {
                System.out.println("Ingrese un nombre con exactamente tres palabras.");
            }

        } while (nombre.split(" ", -1).length != 3
                || nombre.startsWith(" ")
                || nombre.endsWith(" ")
                || nombre.contains("  "));

        return nombre;
    }

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        String nombreCompleto = leerNombreCompletoConTresPalabras("¿Nombre Completo? ", teclado);

        String[] partes = nombreCompleto.split(" ");

        String nombre = partes[0];
        String apellido1 = partes[1];
        String apellido2 = partes[2];

        System.out.println(apellido1 + " " + apellido2 + ", " + nombre);

        System.out.println(("" + apellido1.charAt(0)
                + apellido2.charAt(0) + nombre.charAt(0)).toUpperCase());

    }
}
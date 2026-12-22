package Actividad02_Cadenas_De_Caracteres;
import java.util.Scanner;

public class Actividad02x08 {

    static String leerNombreCompletoConDosPalabras(String mensaje, Scanner teclado) {

        String nombre;

        do {
            System.out.print(mensaje);
            nombre = teclado.nextLine();

            if (nombre.startsWith(" ") || nombre.endsWith(" ")
                    || nombre.split(" ", -1).length != 2) {
                System.out.println( "El nombre completo debe tener dos palabras y un espacio.");
            }

        } while (nombre.startsWith(" ") || nombre.endsWith(" ")
                || nombre.split(" ", -1).length != 2);

        return nombre;
    }

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        String nombre1 = leerNombreCompletoConDosPalabras(
                "¿Nombre Completo 1? ", teclado);

        String nombre2 = leerNombreCompletoConDosPalabras(
                "¿Nombre Completo 2? ", teclado);

        String[] partes1 = nombre1.split(" ");
        String[] partes2 = nombre2.split(" ");

        System.out.println(partes1[0] + " " + partes2[1]);
        System.out.println(partes2[0] + " " + partes1[1]);

    }
}

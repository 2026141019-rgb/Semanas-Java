package Actividad02_Cadenas_De_Caracteres;
import java.util.Scanner;
public class Actividad02x11 {

    static String leerPalabra(String mensaje, Scanner teclado) {
        String palabra;

        do {
            System.out.print(mensaje);
            palabra = teclado.nextLine();

            if (palabra.contains(" ") || palabra.isEmpty()) {
                System.out.println("La palabra no debe contener ningún espacio en blanco.");
            }

        } while (palabra.contains(" ") || palabra.isEmpty());

        return palabra;
    }

    static String invertirPalabra(String palabra) {
        String invertida = "";

        for (int i = palabra.length() - 1; i >= 0; i--) {
            invertida += palabra.charAt(i);
        }

        return invertida;
    }

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        String palabra = leerPalabra("¿Palabra? ", teclado);
        String invertida = invertirPalabra(palabra);

        System.out.println("Palabra Invertida: " + invertida);

        if (palabra.equalsIgnoreCase(invertida)) {
            System.out.println("La palabra " + palabra + " es palíndroma.");
        } else {
            System.out.println("La palabra " + palabra + " no es palíndroma.");
        }

    }
}
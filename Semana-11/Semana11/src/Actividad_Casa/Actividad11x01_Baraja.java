package Actividad_Casa;
import java.util.Scanner;
import java.util.Random;
public class Actividad11x01_Baraja {

	public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int[] numeros = {1, 2, 3, 4, 5, 6, 7, 10, 11, 12};
        String[] palos = {"oros", "copas", "espadas", "bastos"};

        int opcion;

        do {
            System.out.println("\n--- BARAJA ESPAÑOLA ---");
            System.out.println("0) Salir del programa");
            System.out.println("1) Extraer una carta");
            System.out.print("Seleccione una opcion: ");

            opcion = sc.nextInt();

            if (opcion == 1) {

                int numero = numeros[random.nextInt(numeros.length)];
                String palo = palos[random.nextInt(palos.length)];

                String nombre;

                switch (numero) {
                    case 1: nombre = "As"; break;
                    case 10: nombre = "Sota"; break;
                    case 11: nombre = "Caballo"; break;
                    case 12: nombre = "Rey"; break;
                    default: nombre = String.valueOf(numero);
                }

                System.out.println("Carta extraida: " + nombre + " de " + palo);

            } else if (opcion == 0) {

                System.out.println("Programa finalizado.");

            } else {

                System.out.println("Opcion no valida.");

            }

        } while (opcion != 0);

        sc.close();
    }
}

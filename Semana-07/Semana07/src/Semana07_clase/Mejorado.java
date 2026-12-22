package Semana07_clase;
import java.util.ArrayList;
import java.util.Scanner;
public class Mejorado {

	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> lista = new ArrayList<>();
        int opcion;

        do {
            System.out.println("\n--- MENU CON ARRAYLIST ---");
            System.out.println("1. Insertar elemento al inicio de la lista");
            System.out.println("2. Insertar elemento al final de la lista");
            System.out.println("3. Insertar elemento en una posición de la lista");
            System.out.println("4. Salir");
            System.out.println("Lista actual: " + lista);
            System.out.print("Elige opción (1-4): ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    System.out.print("Dato a insertar: ");
                    int d1 = sc.nextInt();
                    lista.add(0, d1); 
                    System.out.println("Insertado " + d1 + " al INICIO");
                    break;

                case 2:
                    System.out.print("Dato a insertar: ");
                    int d2 = sc.nextInt();
                    lista.add(d2); 
                    System.out.println("Insertado " + d2 + " al FINAL");
                    break;

                case 3:
                    System.out.print("Dato a insertar: ");
                    int d3 = sc.nextInt();
                    System.out.print("Posición (0 a " + lista.size() + "): ");
                    int pos = sc.nextInt();
                    if (pos >= 0 && pos <= lista.size()) {
                        lista.add(pos, d3);
                        System.out.println("Insertado " + d3 + " en posición " + pos);
                    } else {
                        System.out.println("Posición fuera de rango");
                    }
                    break;

                case 4:
                    System.out.println("Saliendo... Lista final: " + lista);
                    break;

                default:
                    System.out.println("Opción no válida (1-3)");
            }

        } while (opcion != 4);

    }
}


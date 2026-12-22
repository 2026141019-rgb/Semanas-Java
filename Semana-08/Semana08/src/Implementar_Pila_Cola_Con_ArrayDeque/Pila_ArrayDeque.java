package Implementar_Pila_Cola_Con_ArrayDeque;
import java.util.ArrayDeque;
import java.util.Scanner;
public class Pila_ArrayDeque {

	public static void menu() {
    System.out.println("Menu de Opciones PILAS");
    System.out.println("======================");
    System.out.println("1. Agregar elemento a la Pila");
    System.out.println("2. Eliminar elemento de la Pila");
    System.out.println("3. Mostrar Elemento de la Pila");
    System.out.println("4. Mostrar Toda la Pila");
    System.out.println("5. Salir");
    System.out.print("Elija opcion <1-5>: ");
}

public static void main(String[] args) {

    Scanner teclado = new Scanner(System.in);
    ArrayDeque<Integer> xPila = new ArrayDeque<>();

    int opc, xelem;

    do {
        menu();
        opc = teclado.nextInt();

        switch (opc) {

            case 1:
                System.out.print("Ingrese elemento: ");
                xelem = teclado.nextInt();

                xPila.push(xelem);
                System.out.println("Pila: " + xPila);
                break;

            case 2:
                if (!xPila.isEmpty()) {
                    System.out.println("Elemento eliminado: "
                            + xPila.pop());
                    System.out.println("Pila: " + xPila);
                } else {
                    System.out.println("La pila esta vacia");
                }
                break;

            case 3:
                if (!xPila.isEmpty()) {
                    System.out.println("Tope de la pila: "
                            + xPila.peek());
                } else {
                    System.out.println("La pila esta vacia");
                }
                break;

            case 4:
                if (!xPila.isEmpty()) {
                    System.out.println("Pila completa: " + xPila);
                } else {
                    System.out.println("La pila esta vacia");
                }
                break;

            case 5:
                System.out.println("Fin del programa...");
                break;

            default:
                System.out.println("Opcion no permitida");
        }

    } while (opc != 5);

    teclado.close();
}
}

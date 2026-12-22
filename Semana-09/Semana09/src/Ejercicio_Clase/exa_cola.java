package Ejercicio_Clase;
import java.util.Scanner;
import java.util.ArrayList;
public class exa_cola {
	
	public static void menu() {
        System.out.println("Menu de Opciones COLAS");
        System.out.println("==== == ======== =====");
        System.out.println("1. Agregar estudiante a la Cola");
        System.out.println("2. Atender estudiante de la Cola");
        System.out.println("3. Mostrar primer estudiante de la Cola");
        System.out.println("4. Mostrar Toda la Cola");
        System.out.println("5. Salir");
        System.out.print("Elija opcion <1-5> ");
    }

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        ArrayList<String> xCola = new ArrayList<>();
        int opc;
        String xEstudiante;

        String porcion = "Entrada: Sopa | Segundo: Arroz con pollo | Postre: Gelatina | Liquido: Jugo";

        do {
            menu();
            opc = teclado.nextInt();
            teclado.nextLine();

            switch (opc) {
                case 1:
                    System.out.print("Ingrese nombre del estudiante: ");
                    xEstudiante = teclado.nextLine();
                    xCola.add(xEstudiante);
                    System.out.println(xCola);
                    break;
                case 2:
                    if (!xCola.isEmpty()) {
                        String atendido = xCola.removeFirst();
                        System.out.println("Atendiendo a: " + atendido);
                        System.out.println("Su porcion es: " + porcion);
                        System.out.println(xCola);
                    } else {
                        System.out.println("La cola esta vacia");
                    }
                    break;
                case 3:
                    if (!xCola.isEmpty())
                        System.out.println(xCola.getFirst());
                    else
                        System.out.println("La cola esta vacia");
                    break;
                case 4:
                    System.out.println(xCola);
                    break;
                case 5:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opción no permitida ");
            }
        } while (opc != 5);

    }

}

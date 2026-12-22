package Actividad_Casa;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
public class Actividad_COLAS_02x05 {

	static class Repartidor {
        int seguroSocial;
        String nombre;
        int diasTrabajados;

        Repartidor(int seguroSocial, String nombre,
                   int diasTrabajados) {

            this.seguroSocial = seguroSocial;
            this.nombre = nombre;
            this.diasTrabajados = diasTrabajados;
        }
    }

    static class Trabajo {
        int seguroSocial;
        String entidad;

        Trabajo(int seguroSocial, String entidad) {
            this.seguroSocial = seguroSocial;
            this.entidad = entidad;
        }
    }

    public static Repartidor buscar(
            LinkedList<Repartidor> lista, int numero) {

        for (Repartidor r : lista) {
            if (r.seguroSocial == numero) {
                return r;
            }
        }

        return null;
    }

    public static void insertarOrdenado(
            LinkedList<Repartidor> lista, Repartidor nuevo) {

        int posicion = 0;

        while (posicion < lista.size()
                && lista.get(posicion).seguroSocial
                < nuevo.seguroSocial) {

            posicion++;
        }

        lista.add(posicion, nuevo);
    }

    public static void mostrarLista(
            LinkedList<Repartidor> lista) {

        System.out.println("\nLISTA DE TRABAJADORES");

        for (Repartidor r : lista) {
            System.out.println(
                "Seguro social: " + r.seguroSocial
                + " | Nombre: " + r.nombre
                + " | Dias trabajados: " + r.diasTrabajados
            );
        }
    }

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        LinkedList<Repartidor> lista = new LinkedList<>();
        Queue<Trabajo> cola = new LinkedList<>();

        System.out.print("Cantidad de trabajadores registrados: ");
        int cantidad = teclado.nextInt();

        for (int i = 1; i <= cantidad; i++) {

            System.out.println("\nTrabajador " + i);

            System.out.print("Numero de seguro social: ");
            int numero = teclado.nextInt();

            teclado.nextLine();

            System.out.print("Nombre: ");
            String nombre = teclado.nextLine();

            System.out.print("Dias trabajados: ");
            int dias = teclado.nextInt();

            insertarOrdenado(
                lista,
                new Repartidor(numero, nombre, dias)
            );
        }

        System.out.print("\nCantidad de trabajos del dia: ");
        int cantidadTrabajos = teclado.nextInt();

        for (int i = 1; i <= cantidadTrabajos; i++) {

            System.out.println("\nTrabajo " + i);

            System.out.print("Numero de seguro social: ");
            int numero = teclado.nextInt();

            teclado.nextLine();

            System.out.print("Entidad anunciada: ");
            String entidad = teclado.nextLine();

            cola.offer(new Trabajo(numero, entidad));
        }

        while (!cola.isEmpty()) {

            Trabajo trabajo = cola.poll();

            Repartidor trabajador =
                    buscar(lista, trabajo.seguroSocial);

            if (trabajador != null) {

                trabajador.diasTrabajados++;

                System.out.println(
                    trabajador.nombre + " actualizo sus dias."
                );

            } else {

                System.out.print(
                    "Nuevo trabajador. Ingrese su nombre: "
                );

                String nombre = teclado.nextLine();

                Repartidor nuevo = new Repartidor(
                    trabajo.seguroSocial, nombre, 1
                );

                insertarOrdenado(lista, nuevo);

                System.out.println("Trabajador agregado.");
            }

            System.out.println(
                "Entidad anunciada: " + trabajo.entidad
            );
        }

        mostrarLista(lista);

        teclado.close();
    }
}
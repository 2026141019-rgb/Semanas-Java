package Actividad02;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Scanner;
public class Actividad02x03_Libro {

	 static Scanner sc = new Scanner(System.in);
	    static ArrayList<Libro> libros = new ArrayList<>();

	    public static void main(String[] args) {
	        int opcion;

	        do {
	            System.out.println("\n--- MENU DE LIBROS ---");
	            System.out.println("0. Salir");
	            System.out.println("1. Insertar libro");
	            System.out.println("2. Eliminar libro por ISBN");
	            System.out.println("3. Consultar libro por ISBN");
	            System.out.println("4. Consultar todos los libros");
	            System.out.println("5. Ordenar libros por precio");
	            System.out.println("6. Consultar libros por escritor");
	            System.out.print("Elige una opción: ");

	            opcion = Integer.parseInt(sc.nextLine());

	            switch (opcion) {
	                case 1:
	                    insertar();
	                    break;

	                case 2:
	                    eliminar();
	                    break;

	                case 3:
	                    consultarISBN();
	                    break;

	                case 4:
	                    consultarTodos(libros);
	                    break;

	                case 5:
	                    ordenarPrecio();
	                    break;

	                case 6:
	                    consultarEscritor();
	                    break;

	                case 0:
	                    System.out.println("Programa finalizado.");
	                    break;

	                default:
	                    System.out.println(
	                        "La opción de menú debe estar comprendida entre 0 y 6."
	                    );
	            }

	        } while (opcion != 0);

	        sc.close();
	    }

	    static void insertar() {
	        System.out.print("ISBN: ");
	        String isbn = sc.nextLine();

	        for (Libro l : libros) {
	            if (l.getIsbn().equals(isbn)) {
	                System.out.println(
	                    "Ya existe otro libro con ese ISBN en la lista."
	                );
	                return;
	            }
	        }

	        System.out.print("Título: ");
	        String titulo = sc.nextLine();

	        System.out.print("Escritor: ");
	        String escritor = sc.nextLine();

	        System.out.print("Año de publicación: ");
	        int anio = Integer.parseInt(sc.nextLine());

	        System.out.print("Número de unidades: ");
	        int unidades = Integer.parseInt(sc.nextLine());

	        System.out.print("Precio: ");
	        double precio = Double.parseDouble(
	            sc.nextLine().replace(',', '.')
	        );

	        libros.add(new Libro(
	            isbn, titulo, escritor, anio, unidades, precio
	        ));

	        System.out.println("Se ha insertado el libro en la lista.");
	    }

	    static void eliminar() {
	        System.out.print("ISBN del libro a eliminar: ");
	        String isbn = sc.nextLine();

	        Iterator<Libro> it = libros.iterator();

	        while (it.hasNext()) {
	            Libro l = it.next();

	            if (l.getIsbn().equals(isbn)) {
	                it.remove();
	                System.out.println(
	                    "Se ha eliminado el libro de la lista."
	                );
	                return;
	            }
	        }

	        System.out.println(
	            "No existe ningún libro con ese ISBN en la lista."
	        );
	    }

	    static void consultarISBN() {
	        System.out.print("ISBN del libro a consultar: ");
	        String isbn = sc.nextLine();

	        for (Libro l : libros) {
	            if (l.getIsbn().equals(isbn)) {
	                System.out.println(l);
	                return;
	            }
	        }

	        System.out.println(
	            "No existe ningún libro con ese ISBN en la lista."
	        );
	    }

	    static void consultarTodos(ArrayList<Libro> lista) {
	        if (lista.isEmpty()) {
	            System.out.println("La lista está vacía.");
	            return;
	        }

	        for (int i = 0; i < lista.size(); i++) {
	            System.out.println("(" + i + ") " + lista.get(i));
	        }

	        System.out.println(
	            "Se han consultado " + lista.size()
	            + " libros de la lista."
	        );
	    }

	    static void ordenarPrecio() {
	        if (libros.isEmpty()) {
	            System.out.println("La lista está vacía.");
	            return;
	        }

	        ArrayList<Libro> ordenados = new ArrayList<>(libros);

	        Collections.sort(ordenados,
	            Comparator.comparingDouble(Libro::getPrecio).reversed()
	        );

	        consultarTodos(ordenados);
	    }

	    static void consultarEscritor() {
	        System.out.print("Nombre del escritor: ");
	        String escritor = sc.nextLine();

	        ArrayList<Libro> encontrados = new ArrayList<>();

	        for (Libro l : libros) {
	            if (l.getEscritor().equalsIgnoreCase(escritor)) {
	                encontrados.add(l);
	            }
	        }

	        if (encontrados.isEmpty()) {
	            System.out.println(
	                "No existe ningún libro con ese escritor en la lista."
	            );
	        } else {
	            consultarTodos(encontrados);
	        }
	    }
	}

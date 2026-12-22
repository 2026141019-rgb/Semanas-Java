package Actividad02;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Iterator;
import java.util.Random;
import java.util.Scanner;
public class Actividad02x02 {
	
	public static void main(String [] args) {
		Scanner teclado = new Scanner(System.in);
		Random r = new Random();
		
		String[] palabras = {
				"secuencial","aleatorio","letra","númeero",
				 "frío", "calor", "alto", "bajo", "dibujo",
		         "redacción", "grande", "pequeño", "montaña", "rio"
		};

        ArrayList<String> vector = new ArrayList<>();
        LinkedList<String> enlazada = new LinkedList<>();

        System.out.print("¿Cantidad de cadenas? ");
        int cantidad = teclado.nextInt();

        System.out.println("Se van a generar " + cantidad + " cadenas.");
        System.out.println("Insertando: ");
        
        for (int i = 0; i < cantidad; i++) {
            String palabra = palabras[r.nextInt(palabras.length)];
            vector.add(palabra);
            enlazada.add(palabra);
            System.out.print(palabra + " * ");
        }

        System.out.println("\n\nLista Vector (con Iterador):");
        Iterator<String> it1 = vector.iterator();
        while (it1.hasNext()) {
            System.out.print(it1.next() + " ");
        }

        System.out.println("\nLista Vector (por Posición):");
        for (int i = 0; i < vector.size(); i++) {
            System.out.print(vector.get(i) + " ");
        }

        System.out.println("\nLista Vector (toString):");
        System.out.println(vector);

        System.out.println("\nLista Enlazada (con Iterador):");
        Iterator<String> it2 = enlazada.iterator();
        while (it2.hasNext()) {
            System.out.print(it2.next() + " ");
        }

        System.out.println("\nLista Enlazada (por Posición):");
        for (int i = 0; i < enlazada.size(); i++) {
            System.out.print(enlazada.get(i) + " ");
        }

        System.out.println("\nLista Enlazada (toString):");
        System.out.println(enlazada);
	}

}

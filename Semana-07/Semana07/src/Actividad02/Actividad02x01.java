package Actividad02;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Iterator;
import java.util.Random;
import java.util.Scanner;
public class Actividad02x01 {
	
	public static void main(String [] args) {
		Scanner teclado = new Scanner(System.in);
		Random r = new Random();
		
		ArrayList<Integer> vector = new ArrayList<>();
		LinkedList<Integer> enlazada = new LinkedList<>();
		
		System.out.print("¿Cantidad de Números Enteros? ");
		int cantidad = teclado.nextInt();
		
		System.out.print("Sevan a generar " + "números enteros. ");
		System.out.print("Insertando: ");
		
		for (int i=0; i<cantidad; i++) {
			int numero = r.nextInt(11) + 10;
			vector.add(numero);
			enlazada.add(numero);
			System.out.print(numero + " * ");
			
		}
		System.out.println("\n\nElementos de la Lista Vector de Enteros (con Interador): ");
		Iterator<Integer> it1 = vector.iterator();
		while (it1.hasNext()) {
			System.out.print(it1.next() + " ");
		}
		System.out.println("\nElementos de la Lista Vector de Enteros (por Posición): ");
		for (int i = 0; i < vector.size(); i++) {
			System.out.print(vector.get(i) + " ");
		}
		System.out.print("\nElementos de la Lista Vector de Enteros (Método toString):");
		System.out.println(vector);
		  System.out.println("\nElementos de la Lista Enlazada de Enteros (con Iterador):");
	        Iterator<Integer> it2 = enlazada.iterator();
	        while (it2.hasNext()) {
	            System.out.print(it2.next() + " ");
	        }

	        System.out.println("\nElementos de la Lista Enlazada de Enteros (por Posición):");
	        for (int i = 0; i < enlazada.size(); i++) {
	            System.out.print(enlazada.get(i) + " ");
	        }

	        System.out.println("\nElementos de la Lista Enlazada de Enteros (Método toString):");
	        System.out.println(enlazada);

	}

}

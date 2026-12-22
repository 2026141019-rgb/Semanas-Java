package Actividad_Casa;
import java.util.Stack;
import java.util.Queue;
import java.util.LinkedList;
import java.util.Scanner;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
public class Actividad_COLAS_02x04 {

	  public static Stack<Integer> crearPila(String numero) {

	        Stack<Integer> pila = new Stack<>();

	        for (int i = 0; i < numero.length(); i++) {
	            pila.push(numero.charAt(i) - '0');
	        }

	        return pila;
	    }

	    // Sumar los dos primeros numeros usando dos pilas
	    public static Queue<Integer> sumarPilas(
	            Stack<Integer> pila1, Stack<Integer> pila2) {

	        Queue<Integer> resultado = new LinkedList<>();
	        int acarreo = 0;

	        while (!pila1.isEmpty() || !pila2.isEmpty()
	                || acarreo > 0) {

	            int a = pila1.isEmpty() ? 0 : pila1.pop();
	            int b = pila2.isEmpty() ? 0 : pila2.pop();

	            int suma = a + b + acarreo;

	            resultado.offer(suma % 10);
	            acarreo = suma / 10;
	        }

	        return resultado;
	    }

	    // Sumar el resultado de la cola con un nuevo numero
	    public static Queue<Integer> sumarColaPila(
	            Queue<Integer> cola, Stack<Integer> pila) {

	        Queue<Integer> nuevaCola = new LinkedList<>();
	        int acarreo = 0;

	        while (!cola.isEmpty() || !pila.isEmpty()
	                || acarreo > 0) {

	            int a = cola.isEmpty() ? 0 : cola.poll();
	            int b = pila.isEmpty() ? 0 : pila.pop();

	            int suma = a + b + acarreo;

	            nuevaCola.offer(suma % 10);
	            acarreo = suma / 10;
	        }

	        return nuevaCola;
	    }

	    // Mostrar el resultado en el orden correcto
	    public static void mostrarResultado(Queue<Integer> cola) {

	        Stack<Integer> pila = new Stack<>();

	        while (!cola.isEmpty()) {
	            pila.push(cola.poll());
	        }

	        System.out.print("Suma total: ");

	        boolean inicio = false;

	        while (!pila.isEmpty()) {
	            int digito = pila.pop();

	            if (digito != 0 || inicio || pila.isEmpty()) {
	                System.out.print(digito);
	                inicio = true;
	            }
	        }

	        System.out.println();
	    }

	    public static void main(String[] args) {

	        try {
	            BufferedReader archivo =
	                    new BufferedReader(new FileReader("F.txt"));

	            String numero1 = archivo.readLine();
	            String numero2 = archivo.readLine();

	            if (numero1 == null || numero2 == null) {
	                System.out.println("El archivo debe tener al menos dos numeros.");
	                archivo.close();
	                return;
	            }

	            Stack<Integer> pila1 = crearPila(numero1.trim());
	            Stack<Integer> pila2 = crearPila(numero2.trim());

	            Queue<Integer> resultado = sumarPilas(pila1, pila2);

	            String numero;

	            while ((numero = archivo.readLine()) != null) {

	                if (numero.trim().isEmpty()) {
	                    continue;
	                }

	                Stack<Integer> nuevaPila =
	                        crearPila(numero.trim());

	                resultado = sumarColaPila(resultado, nuevaPila);
	            }

	            archivo.close();

	            mostrarResultado(resultado);

	        } catch (IOException e) {
	            System.out.println("Error al leer el archivo F.txt");
	        }
	    }
	    }

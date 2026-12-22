package Actividad_Casa;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
public class Actividad_COLAS_02x03 {
	
	 public static void main(String[] args) {

	        Scanner teclado = new Scanner(System.in);

	        // Cola de carritos disponibles
	        Queue<Integer> carritos = new LinkedList<>();

	        for (int i = 1; i <= 25; i++) {
	            carritos.offer(i);
	        }

	        // Colas de las tres cajas
	        Queue<Integer> caja1 = new LinkedList<>();
	        Queue<Integer> caja2 = new LinkedList<>();
	        Queue<Integer> caja3 = new LinkedList<>();

	        System.out.print("Ingrese la cantidad de clientes: ");
	        int cantidad = teclado.nextInt();

	        int cliente = 1;

	        while (cliente <= cantidad) {

	            if (carritos.isEmpty()) {

	                if (!caja1.isEmpty()) {
	                    caja1.poll();
	                } else if (!caja2.isEmpty()) {
	                    caja2.poll();
	                } else if (!caja3.isEmpty()) {
	                    caja3.poll();
	                } else {
	                    System.out.println("No hay carritos disponibles.");
	                    break;
	                }

	                carritos.offer(1);
	                System.out.println("Un cliente pago y libero un carrito.");
	            }

	            int carrito = carritos.poll();

	            System.out.println("Cliente " + cliente
	                    + " recibe el carrito " + carrito);

	            if (caja1.size() <= caja2.size()
	                    && caja1.size() <= caja3.size()) {

	                caja1.offer(cliente);
	                System.out.println("Cliente " + cliente + " va a la caja 1.");

	            } else if (caja2.size() <= caja3.size()) {

	                caja2.offer(cliente);
	                System.out.println("Cliente " + cliente + " va a la caja 2.");

	            } else {

	                caja3.offer(cliente);
	                System.out.println("Cliente " + cliente + " va a la caja 3.");
	            }

	            cliente++;
	        }

	        System.out.println("\nClientes en caja 1: " + caja1.size());
	        System.out.println("Clientes en caja 2: " + caja2.size());
	        System.out.println("Clientes en caja 3: " + caja3.size());

	        System.out.println("Carritos disponibles: " + carritos.size());

	        teclado.close();
	    }
	}
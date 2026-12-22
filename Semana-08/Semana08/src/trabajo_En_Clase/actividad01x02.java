package trabajo_En_Clase;
import java.util.ArrayDeque;
public class actividad01x02 {

	 public static void main(String[] args) {

	        // PILA
	        ArrayDeque<String> pila = new ArrayDeque<>();

	        pila.push("Ana");
	        pila.push("Luis");
	        pila.push("Pedro");

	        System.out.println("PILA (LIFO)");
	        while (!pila.isEmpty()) {
	            System.out.println(pila.pop());
	        }

	        // COLA
	        ArrayDeque<String> cola = new ArrayDeque<>();

	        cola.offer("Ana");
	        cola.offer("Luis");
	        cola.offer("Pedro");

	        System.out.println("\nCOLA (FIFO)");
	        while (!cola.isEmpty()) {
	            System.out.println(cola.poll());
	        }
	    }
	
}

package Actividad_Casa;
import java.util.Queue;
import java.util.LinkedList;
public class Actividad_COLAS_02x02 {

	 public static boolean sonIdenticas(Queue<Integer> cola1,
             Queue<Integer> cola2) {
		 if (cola1.size() != cola2.size()) {
			 return false;
			 }

		 return cola1.equals(cola2);
		 }

	 public static void main(String[] args) {
		 Queue<Integer> cola1 = new LinkedList<>();
		 Queue<Integer> cola2 = new LinkedList<>();
		 cola1.offer(10);
		 cola1.offer(20);
		 cola1.offer(30);
		 
		 cola2.offer(10);
		 cola2.offer(20);
		 cola2.offer(30);
		 
		 System.out.println("Cola 1: " + cola1);
		 System.out.println("Cola 2: " + cola2);
		 
		 if (sonIdenticas(cola1, cola2)) {
			 System.out.println("Las colas son identicas.");
			 } else {
				 System.out.println("Las colas son diferentes.");
				 }
		 }

}
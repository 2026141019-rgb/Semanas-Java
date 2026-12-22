package Actividad_Casa;
import java.util.Stack;
public class Actividad_PILAS_01x01 {
	
	 public static void copiarPila(Stack<Integer> fuente,
             Stack<Integer> destino) {
		 Stack<Integer> auxiliar = new Stack<>();
		 while (!fuente.isEmpty()) {
			 auxiliar.push(fuente.pop());
			 }
		 while (!auxiliar.isEmpty()) {
			 int elemento = auxiliar.pop();
			 destino.push(elemento);
			 fuente.push(elemento);
			 }
		 }

	 public static void main(String[] args) {
		 Stack<Integer> fuente = new Stack<>();
		 Stack<Integer> destino = new Stack<>();
		 fuente.push(10);
		 fuente.push(20);
		 fuente.push(30);
		 fuente.push(40);
		 fuente.push(50);
		 System.out.println("===== PILA FUENTE =====");
		 System.out.println(fuente);
		 copiarPila(fuente, destino);
		 System.out.println("\n===== PILA DESTINO =====");
		 System.out.println(destino);
		 System.out.println("\n===== PILA FUENTE FINAL =====");
		 System.out.println(fuente);
		 }
	 }

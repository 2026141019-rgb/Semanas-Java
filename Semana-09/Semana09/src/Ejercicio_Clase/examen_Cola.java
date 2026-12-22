package Ejercicio_Clase;
import java.util.LinkedList;
import java.util.Queue;
public class examen_Cola {
	
	 static class Porcion {
	        String entrada;
	        String segundo;
	        String postre;
	        String liquido;

	        Porcion(String entrada, String segundo, String postre, String liquido) {
	            this.entrada = entrada;
	            this.segundo = segundo;
	            this.postre = postre;
	            this.liquido = liquido;
	        }
	        public String toString() {
	            return "Entrada: " + entrada + " | Segundo: " + segundo +
	                   " | Postre: " + postre + " | Líquido: " + liquido;
	        }
	    }

	    public static void main(String[] args) {
	        Queue<String> cola = new LinkedList<>();
	        cola.offer("Ana");
	        cola.offer("Luis");
	        cola.offer("María");
	        cola.offer("Pedro");

	        System.out.println("Cola actual: " + cola);

	        Porcion porcionDeHoy = new Porcion("Sopa de verduras", "Arroz con pollo", "Gelatina", "Jugo de maracuyá");

	        while (!cola.isEmpty()) {
	            String estudiante = cola.poll();
	            System.out.println("\nAtendiendo a: " + estudiante);
	            System.out.println("Recibe su porción -> " + porcionDeHoy);
	            System.out.println("Quedan en cola: " + cola);
	        }

	        System.out.println("\n¡Cola vacía! Se acabó el almuerzo.");
	    }
	}

package ejercicios_Clase;

public class Ejercicio_clase10x03 {

	 public static void main(String[] args) {

	        int[] xA = {8, -5, 3, 7, 1, 4, 1, 9, 1};
	        int origen = 1;

	        int[] indices = new int[xA.length];
	        int cantidad = 0;

	        for (int i = 0; i < xA.length; i++) {
	            if (xA[i] == origen) {
	                indices[cantidad] = i;
	                cantidad++;
	            }
	        }

	        System.out.print("Indices encontrados: [");

	        for (int i = 0; i < cantidad; i++) {
	            System.out.print(indices[i]);

	            if (i < cantidad - 1) {
	                System.out.print(", ");
	            }
	        }

	        System.out.println("]");
	        System.out.println("Cantidad de veces encontrado: " + cantidad);
	    }
	}

package Act09_AED_Func;
import java.util.Scanner;
public class Actividad1x01 {
	// Función para obtener el número menor
	  public static int obtenerMinimo(int numeroA, int numeroB, int numeroC) {
		  int minimo = numeroA;

	        if (numeroB < minimo) {
	            minimo = numeroB;
	        }

	        if (numeroC < minimo) {
	            minimo = numeroC;
	        }

	        return minimo;
	    }

	    // Función para obtener el número mayor
	    public static int obtenerMaximo(int numeroA, int numeroB, int numeroC) {

	        int maximo = numeroA;

	        if (numeroB > maximo) {
	            maximo = numeroB;
	        }

	        if (numeroC > maximo) {
	            maximo = numeroC;
	        }

	        return maximo;
	    }

	    public static void main(String[] args) {

	        Scanner teclado = new Scanner(System.in);

	        System.out.print("Ingrese el primer número: ");
	        int numeroA = teclado.nextInt();

	        System.out.print("Ingrese el segundo número: ");
	        int numeroB = teclado.nextInt();

	        System.out.print("Ingrese el tercer número: ");
	        int numeroC = teclado.nextInt();

	        int minimo = obtenerMinimo(numeroA, numeroB, numeroC);
	        int maximo = obtenerMaximo(numeroA, numeroB, numeroC);

	        System.out.println("Mínimo: " + minimo);
	        System.out.println("Máximo: " + maximo);
	  }
}


package Act09_AED_Func;
import java.util.Scanner;
public class Actividad1x09 {

	 public static int calcularMaximoComunDivisor(int a, int b) {
		   while (b != 0) {
	            int aux = b;
	            b = a % b;
	            a = aux;
	        }

	        return a;
	    }

	    public static int calcularMinimoComunMultiplo(int a, int b) {

	        return (a * b) / calcularMaximoComunDivisor(a, b);
	    }

	    public static void main(String[] args) {

	        Scanner teclado = new Scanner(System.in);

	        int continuar = 1;

	        while (continuar > 0) {

	            System.out.print("¿Primer Número? ");
	            int numero1 = teclado.nextInt();

	            System.out.print("¿Segundo Número? ");
	            int numero2 = teclado.nextInt();

	            if (numero1 > 0 && numero2 > 0) {

	                System.out.println("Máximo Común Divisor de "
	                        + numero1 + " y " + numero2 + ": "
	                        + calcularMaximoComunDivisor(numero1, numero2));

	                System.out.println("Mínimo Común Múltiplo de "
	                        + numero1 + " y " + numero2 + ": "
	                        + calcularMinimoComunMultiplo(numero1, numero2));

	            } else {
	                System.out.println("Los dos números deben ser positivos.");
	            }

	            System.out.print("¿Desea procesar otro par de números (0 para salir)? ");
	            continuar = teclado.nextInt();
	        }
	 }
}

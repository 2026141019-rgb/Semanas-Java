package Ejercicios_actividad2;
import java.util.Scanner;
public class ejercicio01x05 {

	public static double redondeo(double cantidad, int decimales) {
		 double factor = Math.pow(10, decimales);
	        return Math.round(cantidad * factor) / factor;
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Ingrese cantidad: ");
	        double cantidad = sc.nextDouble();

	        System.out.print("Ingrese decimales: ");
	        int decimales = sc.nextInt();

	        System.out.println("Resultado: " + redondeo(cantidad, decimales));
	    }
}
	    
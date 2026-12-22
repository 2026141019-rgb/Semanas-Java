package Act09_AED_Func;
import java.util.Scanner;
public class Actividad1x10 {

	   public static double calcularCargoPorEstacionar(double horas) {
		   double cargo = 2;

	        if (horas > 3)
	            cargo += Math.ceil(horas - 3) * 0.50;

	        if (cargo > 10)
	            cargo = 10;

	        return cargo;
	    }

	    public static void main(String[] args) {

	        Scanner teclado = new Scanner(System.in);

	        System.out.print("¿Número de Conductores? ");
	        int conductores = teclado.nextInt();

	        for (int i = 1; i <= conductores; i++) {

	            System.out.println("\nCONDUCTOR " + i + ":");
	            System.out.print("¿Tiempo en Horas? ");
	            double horas = teclado.nextDouble();

	            if (horas >= 0 && horas <= 24) {
	                double cargo = calcularCargoPorEstacionar(horas);
	                System.out.printf("Cargo por Estacionar: %.2f euros%n", cargo);
	            } else {
	                System.out.println("El tiempo debe estar comprendido entre 0 y 24 horas.");
	            }
	        }
	   }
}

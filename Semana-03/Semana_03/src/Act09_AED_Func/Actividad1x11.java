package Act09_AED_Func;
import java.util.Scanner;
public class Actividad1x11 {

	 public static double calcularSueldoBruto(int cat, double hn, double he) {
		   if (cat == 1) return hn * 39.95 + he * 49.95;
	        if (cat == 2) return hn * 29.95 + he * 39.95;
	        return hn * 19.95 + he * 29.95;
	    }

	    public static double calcularSueldoNeto(int cat, double bruto) {
	        if (cat == 1) return bruto * 0.84;
	        if (cat == 2) return bruto * 0.86;
	        return bruto * 0.88;
	    }

	    public static void main(String[] args) {
	        Scanner teclado = new Scanner(System.in);

	        System.out.print("¿Número de Empleados? ");
	        int n = teclado.nextInt();

	        for (int i = 1; i <= n; i++) {
	            System.out.print("¿Categoría? ");
	            int cat = teclado.nextInt();

	            System.out.print("¿Horas Normales? ");
	            double hn = teclado.nextDouble();

	            System.out.print("¿Horas Extraordinarias? ");
	            double he = teclado.nextDouble();

	            if (cat >= 1 && cat <= 3 && hn >= 0 && he >= 0) {
	                double bruto = calcularSueldoBruto(cat, hn, he);
	                double neto = calcularSueldoNeto(cat, bruto);

	                System.out.printf("Sueldo Bruto: %.2f%n", bruto);
	                System.out.printf("Sueldo Neto: %.2f%n", neto);
	            } else {
	                System.out.println("Datos incorrectos.");
	            }
	        }
	 }
}

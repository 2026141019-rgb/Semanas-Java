package Actividad03;
import java.util.Scanner;
public class ejercicios_activ_03x06 {

	 public static void main(String[] args) {
		
		  Scanner teclado = new Scanner(System.in);

	        double presupuesto;
	        double ginecologia;
	        double traumatologia;
	        double pediatria;

	        System.out.print("Ingrese el presupuesto anual: ");
	        presupuesto = teclado.nextDouble();

	        ginecologia = presupuesto * 0.40;
	        traumatologia = presupuesto * 0.30;
	        pediatria = presupuesto * 0.30;

	        System.out.println("Dinero para Ginecologia: " + ginecologia);
	        System.out.println("Dinero para Traumatologia: " + traumatologia);
	        System.out.println("Dinero para Pediatria: " + pediatria);
	 }

}

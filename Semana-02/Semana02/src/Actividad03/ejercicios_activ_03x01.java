package Actividad03;
import java.util.Scanner;
public class ejercicios_activ_03x01 {
	
    public static void main(String[] args) {
    	
    	Scanner teclado = new Scanner(System.in);
    	
    	double soles;
    	double tipoCambio;
    	double dolares;
    	
    	  System.out.print("Ingrese la cantidad en soles: ");
    	  soles = teclado.nextDouble();
    	  
          System.out.print("Ingrese el tipo de cambio: ");
          tipoCambio = teclado.nextDouble();
          
          dolares = soles /  tipoCambio;
          
          System.out.println("La cantidad en dolares es: " + dolares);
    }


}

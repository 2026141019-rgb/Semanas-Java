package Ejercicios_actividad2;
import java.util.Scanner;
public class ejercicio01x06 {

	   public static boolean digito(char c) {
		   return c >= '0' && c <= '9';
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Ingrese un caracter: ");
	        char c = sc.next().charAt(0);

	        System.out.println("Es digito: " + digito(c));
	}
}

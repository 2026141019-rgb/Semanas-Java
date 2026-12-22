package Ejercicios_actividad2;
import java.util.Scanner;
import java.util.Scanner;

public class ejercicio01x04 {


	   public static boolean vocal(char c) {
		   return c == 'a' || c == 'e' || c == 'i' ||
	               c == 'o' || c == 'u';
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Ingrese un caracter: ");
	        char c = sc.next().charAt(0);

	        System.out.println("Es vocal: " + vocal(c));
	   }
}



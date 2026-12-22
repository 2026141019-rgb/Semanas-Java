package Ejercicio_actividad3;
import java.util.Scanner;
public class ejercicio03x02 {

	static boolean vocal(char c) {
		return c == 'a' || c == 'e' || c == 'i' ||
	               c == 'o' || c == 'u';
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Ingrese un carácter: ");
	        char c = sc.next().charAt(0);

	        System.out.println("¿Es vocal? " + vocal(c));
	}
}

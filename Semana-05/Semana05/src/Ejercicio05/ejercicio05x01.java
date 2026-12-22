package Ejercicio05;
import java.util.Scanner;
public class ejercicio05x01 {
	
	public static int factorialR(int n) {
		if(n<=1)
			return 1;
		else
		return n*factorialR(n-1);
	}

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		System.out.println("Ingrese valor de n: ");
		int n = teclado.nextInt();
		System.out.println("Factorial es: " + factorialR(n));
		
	}	
}

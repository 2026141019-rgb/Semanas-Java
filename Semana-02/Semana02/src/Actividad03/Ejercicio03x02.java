package Actividad03;
import java.util.Scanner;
public class Ejercicio03x02 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		int n;
		System.out.println("Ingrese un numero");
		n = teclado.nextInt();
		switch(n) {
		case 1:
			System.out.println("a");
			break;
		case 2:
			System.out.println("e");
			break;
		case 3:
			System.out.println("i");
			break;
		case 4:
			System.out.println("o");
			
		case 5:
			System.out.println("u");
			break;
			default:
				System.out.println("Ingrese el valo entre 1 al 5");
			break; 
		}
		
	}
}

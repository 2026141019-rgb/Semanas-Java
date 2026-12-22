package Ejercicio_actividad3;
import java.util.Scanner;
public class ejercicio03X01 {

	static boolean digito(char c) {
		return c >= '0' && c <= '9';
	}
	 public static void main(String[] args) {
		 Scanner tecla = new Scanner(System.in);
		 
		 System.out.print("Ingrese un caracter: ");
		 char c = tecla.next().charAt(0);
		 
		 System.out.println("¿Es dígito?" + digito(c));
		 
	 }
}

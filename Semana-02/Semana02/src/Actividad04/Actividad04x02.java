package Actividad04;
import java.util.Scanner;
public class Actividad04x02 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		int xC=1;
		while(xC==1) {
		
		System.out.print("Ingrese un numero entero");
		int n = teclado.nextInt();
		if(n>0)
			System.out.print("Es POSITIVO ");
		else if(n<0)
			System.out.print("Es NEGATIVO ");
		else 
			System.out.println("Es cero ");
		
		System.out.print("Desea continuar?<1Si/2No> ");
		xC=teclado.nextInt();
			
		}
	}
}

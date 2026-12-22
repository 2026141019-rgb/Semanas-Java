package actividad01_de_semana;

import java.util.Scanner;

public class par_o_impar_2 {

	public static void main(String[] args){
		
		Scanner leer = new Scanner(System.in);
		int n1, n2;
		
		System.out.println("Ingrese el primer numero");
		n1 = leer.nextInt();
		
		System.out.println("Ingrese le segundo numero");
		n2 = leer.nextInt();
		
		if (n1 % 2 == 0) {
			System.out.println(n1 + " es PAR ");
		} else {
			System.out.println(n1 + " es IMPAR ");
		}
		if (n2 % 2 == 0) {
			System.out.println(n2 + " es PAR ");
		} else {
			System.out.println(n2 + " es IMPAR ");
		}
		leer.close();
		
	}
}

package Casos_Practicos3;
import java.util.Scanner;
public class actividad03x03 {

	  public static void main(String[] args) {
		  Scanner teclado = new Scanner(System.in);
	        double[][] matriz = new double[3][2];

	        for (int fila = 0; fila < matriz.length; fila++) {
	            for (int columna = 0; columna < matriz[fila].length; columna++) {
	                System.out.print("Ingrese un valor: ");
	                matriz[fila][columna] = teclado.nextDouble();
	            }
	        }

	        System.out.println("Matriz:");

	        for (int fila = 0; fila < matriz.length; fila++) {
	            for (int columna = 0; columna < matriz[fila].length; columna++) {
	                System.out.print(matriz[fila][columna] + " ");
	            }
	            System.out.println();
	        }
	  }

}

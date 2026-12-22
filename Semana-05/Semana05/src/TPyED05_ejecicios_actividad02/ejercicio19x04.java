package TPyED05_ejecicios_actividad02;
import java.util.Scanner;
public class ejercicio19x04 {

	   public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Ingrese el numero de discos: ");
	        int n = sc.nextInt();

	        int movimientos = (int) Math.pow(2, n) - 1;

	        for (int i = 1; i <= movimientos; i++) {
	            System.out.println("Movimiento " + i);
	        }

	        sc.close();
	    }
	}
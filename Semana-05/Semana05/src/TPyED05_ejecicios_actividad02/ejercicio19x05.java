package TPyED05_ejecicios_actividad02;
import java.util.Scanner;
public class ejercicio19x05 {

	 static int combinacion(int n, int k) {
	        if (k == 0 || k == n)
	            return 1;

	        return combinacion(n - 1, k - 1)
	             + combinacion(n - 1, k);
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Ingrese n (1 a 9): ");
	        int n = sc.nextInt();

	        if (n > 0 && n < 10) {
	            System.out.print("(x + 1)^" + n + " = ");

	            for (int i = n; i >= 0; i--) {
	                System.out.print(combinacion(n, i)
	                        + "*x**" + i);

	                if (i > 0)
	                    System.out.print(" + ");
	            }
	            System.out.println();
	        } else {
	            System.out.println("Ingrese un numero entre 1 y 9.");
	        }

	        sc.close();
	    }
	}
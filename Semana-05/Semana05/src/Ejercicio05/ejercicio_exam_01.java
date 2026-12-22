package Ejercicio05;
import java.util.Scanner;
public class ejercicio_exam_01 {

	  static int factorial(int n) {
	        int f = 1;

	        for (int i = 1; i <= n; i++) {
	            f = f * i;
	        }

	        return f;
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Ingrese un numero: ");
	        int n = sc.nextInt();

	        System.out.println("Factorial: " + factorial(n));

	        sc.close();
	    }
	}
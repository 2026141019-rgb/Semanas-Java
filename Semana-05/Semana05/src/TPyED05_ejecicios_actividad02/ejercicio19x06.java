package TPyED05_ejecicios_actividad02;
import java.util.Scanner;
public class ejercicio19x06 {

	   static int det(int[][] a, int n) {
	        if (n == 1) return a[0][0];

	        int resultado = 0;

	        for (int j = 0; j < n; j++) {
	            int[][] m = new int[n - 1][n - 1];

	            for (int i = 1; i < n; i++) {
	                int c = 0;
	                for (int k = 0; k < n; k++) {
	                    if (k != j) m[i - 1][c++] = a[i][k];
	                }
	            }

	            resultado += (j % 2 == 0 ? 1 : -1)
	                    * a[0][j] * det(m, n - 1);
	        }
	        return resultado;
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Tamaño de la matriz: ");
	        int n = sc.nextInt();
	        int[][] a = new int[n][n];

	        for (int i = 0; i < n; i++)
	            for (int j = 0; j < n; j++)
	                a[i][j] = sc.nextInt();

	        System.out.println("Determinante: " + det(a, n));
	        sc.close();
	    }
	}
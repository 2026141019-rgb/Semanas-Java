package Actividad_en_clase;
import java.util.Random;
public class ejercicio01x02_clase {
	 public static void main(String[] args) {
	        Random rdn = new Random();
	        int[][] xB = new int[3][3];
	        for (int i = 0; i < 3; i++)
	            for (int j = 0; j < 3; j++)
	                xB[i][j] = rdn.nextInt(10);

	        for (int i = 0; i < 3; i++) {
	            for (int j = 0; j < 3; j++)
	                System.out.printf(" %d |", xB[i][j]);

	            System.out.println();
	    }
	}
}

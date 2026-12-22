package ejercicios_Clase;
import java.util.Arrays;
public class ejer11x01_OrdBurbuja {
	
	public static void burbuja(int[] xVector) {
		int n =xVector.length;
		int i,j;
		for (i = 0; i < n - 1; i++) {
			for (j = i+1; j < n ; j++) {
				if (xVector[i] > xVector[j]) {
					int temp = xVector [i];
					xVector[i] = xVector[j];
					xVector[j] = temp;
					
				}
			}
		}
	}
	 public static void main(String[] args) {

	        int[] xV = {7, 5, 0, 4, 3, 1, 0};

	        System.out.println("Vector original:");
	        System.out.println(Arrays.toString(xV));

	        burbuja(xV);

	        System.out.println("Vector ordenado:");
	        System.out.println(Arrays.toString(xV));
	}

}

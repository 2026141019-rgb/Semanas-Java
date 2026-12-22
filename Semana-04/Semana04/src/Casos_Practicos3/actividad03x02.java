package Casos_Practicos3;
import java.util.Arrays;
import java.util.Random;
public class actividad03x02 {

	  public static void main(String[] args) {
		  int[] vector = new int[10];
	        Random aleatorio = new Random();

	        for (int i = 0; i < vector.length; i++) {
	            vector[i] = aleatorio.nextInt(10) + 1;
	        }

	        System.out.println("Vector original:");
	        System.out.println(Arrays.toString(vector));

	        Arrays.sort(vector);

	        System.out.println("Vector ordenado:");
	        System.out.println(Arrays.toString(vector));
	  }
}

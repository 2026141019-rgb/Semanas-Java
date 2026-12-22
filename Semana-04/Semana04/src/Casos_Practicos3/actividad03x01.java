package Casos_Practicos3;
import java.util.Random;
public class actividad03x01 {

    public static void main(String[] args) {
    	 int[] vector = new int[10];
         Random aleatorio = new Random();

         for (int i = 0; i < vector.length; i++) {
             vector[i] = aleatorio.nextInt(10) + 1;
         }

         for (int i = 0; i < vector.length; i++) {
             System.out.println(vector[i]);
         }
    
    }
}

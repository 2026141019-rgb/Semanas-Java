package ejercicios_Clase;
import java.util.Arrays;
public class Ejercicio_clase10x02 {

		public static int busqBinaria(int[] xVector, int origen) {
		    int bajo = 0;
		    int alto = xVector.length - 1;
		    while (bajo <= alto) {
		        int medio = (bajo + alto) / 2;
		        if (xVector[medio] == origen) {  
		            return medio;
		        } else if (xVector[medio] < origen) {
		        	bajo = medio + 1;
		        	
		        } else {
		        	alto = medio - 1;
		        }
		    }
		    return -1;
		}
		public static void main(String[] args) {
			int[] xA= {-5,-1,2,3,3,3,3,3,7,8,9,14};
			System.out.println(Arrays.toString(xA));
			int x;
			x=busqBinaria(xA,20);
			if(x!=-1)
				System.out.println("Encontrado en xA["+x+"]");
			else
				System.out.println("NO Encontrado");
		}
	}

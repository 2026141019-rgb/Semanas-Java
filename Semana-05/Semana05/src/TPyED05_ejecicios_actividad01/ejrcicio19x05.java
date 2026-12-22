package TPyED05_ejecicios_actividad01;

public class ejrcicio19x05 {

	  static void permutar(int[] a, int inicio) {
	        if (inicio == a.length) {
	            System.out.println(java.util.Arrays.toString(a));
	            return;
	        }

	        for (int i = inicio; i < a.length; i++) {
	            int aux = a[inicio];
	            a[inicio] = a[i];
	            a[i] = aux;

	            permutar(a, inicio + 1);

	            aux = a[inicio];
	            a[inicio] = a[i];
	            a[i] = aux;
	        }
	    }

	    public static void main(String[] args) {
	        int[] numeros = {1, 2, 3};
	        permutar(numeros, 0);
	    }
	}

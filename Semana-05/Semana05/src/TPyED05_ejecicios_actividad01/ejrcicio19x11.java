package TPyED05_ejecicios_actividad01;

public class ejrcicio19x11 {

	   static int product(int[] v, int b, int n) {
	        if (n == 0)
	            return 1;

	        int p = product(v, b, n - 1);

	        if (v[n - 1] > b)
	            return v[n - 1] * p;

	        return p;
	    }

	    public static void main(String[] args) {
	        int[] v = {2, 5, 8, 3};
	        int b = 4;

	        System.out.println("Producto: "
	                + product(v, b, v.length));
	    }
	}
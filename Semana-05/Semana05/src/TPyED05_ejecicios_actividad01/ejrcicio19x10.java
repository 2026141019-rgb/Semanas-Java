package TPyED05_ejecicios_actividad01;

public class ejrcicio19x10 {

	 static int max(int x, int y) {
	        if (x > y)
	            return x;
	        else
	            return y;
	    }

	    static int maxarray(int[] a, int n) {
	        if (n == 1)
	            return a[0];

	        return max(maxarray(a, n - 1), a[n - 1]);
	    }

	    public static void main(String[] args) {
	        int[] a = {4, 9, 2, 7, 5};

	        System.out.println("Mayor: " + maxarray(a, a.length));
	    }
	}
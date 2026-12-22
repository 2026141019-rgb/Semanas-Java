package TPyED05_ejecicios_actividad01;

public class ejrcicio19x02 {

	   static long factorial(long n) {
	        if (n == 0 || n == 1)
	            return 1;
	        else
	            return n * factorial(n - 1);
	    }

	    public static void main(String[] args) {
	        long n = 5;

	        System.out.println("Factorial: " + factorial(n));
	    }
	}

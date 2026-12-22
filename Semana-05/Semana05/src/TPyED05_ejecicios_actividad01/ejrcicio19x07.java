package TPyED05_ejecicios_actividad01;

public class ejrcicio19x07 {

	 static int ackermann(int m, int n) {
	        if (m == 0)
	            return n + 1;

	        if (n == 0)
	            return ackermann(m - 1, 1);

	        return ackermann(m - 1, ackermann(m, n - 1));
	    }

	    public static void main(String[] args) {
	        System.out.println("Resultado: " + ackermann(2, 3));
	    }
	}
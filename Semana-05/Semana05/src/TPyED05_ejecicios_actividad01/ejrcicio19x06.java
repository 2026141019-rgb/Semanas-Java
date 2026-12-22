package TPyED05_ejecicios_actividad01;

public class ejrcicio19x06 {

	   static double G(int x, int y) {
	        if (x >= y)
	            return 1.0 / G(x - y + 1, y);
	        else
	            return 2 * x - y;
	    }

	    public static void main(String[] args) {
	        System.out.println("G(8,6) = " + G(8, 6));
	        System.out.println("G(100,10) = " + G(100, 10));
	    }
	}
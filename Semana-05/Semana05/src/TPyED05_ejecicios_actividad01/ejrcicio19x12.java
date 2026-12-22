package TPyED05_ejecicios_actividad01;

public class ejrcicio19x12 {

	   static double G(int x, int y) {
	        while (x >= y) {
	            x = x - y + 1;
	        }

	        return 2.0 * x - y;
	    }

	    public static void main(String[] args) {
	        System.out.println("G(8,6) = " + G(8, 6));
	        System.out.println("G(100,10) = " + G(100, 10));
	    }
	}
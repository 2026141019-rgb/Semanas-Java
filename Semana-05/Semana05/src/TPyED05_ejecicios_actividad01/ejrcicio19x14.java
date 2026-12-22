package TPyED05_ejecicios_actividad01;

public class ejrcicio19x14 {

	  static void dibujar(int x1, int y1, int x2, int y2) {
	        if (Math.abs(x2 - x1) <= 1 &&
	            Math.abs(y2 - y1) <= 1) {
	            System.out.println("(" + x1 + "," + y1 + 
	                               ") -> (" + x2 + "," + y2 + ")");
	            return;
	        }

	        int xm = (x1 + x2) / 2;
	        int ym = (y1 + y2) / 2;

	        dibujar(x1, y1, xm, ym);
	        dibujar(xm, ym, x2, y2);
	    }

	    public static void main(String[] args) {
	        dibujar(0, 0, 8, 4);
	    }
	}
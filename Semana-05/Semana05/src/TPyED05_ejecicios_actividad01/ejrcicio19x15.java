package TPyED05_ejecicios_actividad01;

public class ejrcicio19x15 {

	 static String convertir(int n) {
	        if (n < 10 && n >= 0)
	            return "" + n;

	        if (n < 0)
	            return "-" + convertir(-n);

	        return convertir(n / 10) + (n % 10);
	    }

	    public static void main(String[] args) {
	        int numero = 12345;
	        System.out.println(convertir(numero));
	    }
	}
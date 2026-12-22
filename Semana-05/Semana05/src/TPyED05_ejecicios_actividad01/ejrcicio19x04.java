package TPyED05_ejecicios_actividad01;

public class ejrcicio19x04 {

	 static int vocales(String cd) {
	        if (cd.isEmpty())
	            return 0;

	        char c = Character.toLowerCase(cd.charAt(0));

	        if ("aeiou".indexOf(c) >= 0)
	            return 1 + vocales(cd.substring(1));

	        return vocales(cd.substring(1));
	    }

	    public static void main(String[] args) {
	        String texto = "Hola mundo";

	        System.out.println("Cantidad de vocales: "
	                + vocales(texto));
	    }
	}
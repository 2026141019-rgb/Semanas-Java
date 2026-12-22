package Act09_AED_Func;

public class Actividad1x08 {

	 public static int sumaDivisores(int n) {
		 int suma = 0;

	        for (int i = 1; i < n; i++)
	            if (n % i == 0)
	                suma += i;

	        return suma;
	    }

	    public static boolean sonAmigos(int a, int b) {
	        return sumaDivisores(a) == b &&
	               sumaDivisores(b) == a;
	    }

	    public static void main(String[] args) {

	        for (int a = 1; a <= 500; a++) {
	            for (int b = 1; b <= 500; b++) {

	                if (sonAmigos(a, b))
	                    System.out.println("Los números " + a +
	                            " y " + b + " son amigos.");
	            }
	        }
	 }
}

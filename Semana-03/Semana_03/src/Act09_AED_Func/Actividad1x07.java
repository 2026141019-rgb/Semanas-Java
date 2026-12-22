package Act09_AED_Func;

public class Actividad1x07 {

	public static boolean esPerfecto(int n) {
		  int suma = 0;

	        for (int i = 1; i < n; i++)
	            if (n % i == 0)
	                suma += i;

	        return suma == n;
	    }

	    public static void main(String[] args) {

	        for (int i = 1; i <= 10000; i++)
	            if (esPerfecto(i))
	                System.out.println("El número " + i + " es perfecto.");
	}
}

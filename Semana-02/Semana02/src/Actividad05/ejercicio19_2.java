package Actividad05;

public class ejercicio19_2 {

	static public long factorial(long n)
	{
	    if (n == 0 || n == 1)
	        return 1;
	    else
	        return n * factorial(--n);
	}
	
	public static void main(String[] args) {
		System.out.println("Factorial de 5: " + factorial(5));
		
	}
}

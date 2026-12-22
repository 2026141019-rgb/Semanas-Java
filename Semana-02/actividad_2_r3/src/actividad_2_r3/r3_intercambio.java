package actividad_2_r3;

public class r3_intercambio {

	public static void main(String[] args) {
		
		int a = 5;
		int b = 10;
		int aux;
		
		System.out.println("Antes del intercambio:");
		System.out.println("a ="  + a);
		System.out.println("b =" + b);
		
		aux = a;
		a = b;
		b = aux;
		
		System.out.println("Despues del intercambio:");
		System.out.println("a =" + b);
		System.out.println("b = " + a);
		
	}
}

package actividad_2_r3;

public class r4_operaciones {

	public static void main(String[] args) {
		
		int x = 1;
		int y = 2;
		double N = 4.7;
		double M = 3.2;
		
		// Valor de cada variable
		System.out.println("Valor de x = " + x);
		System.out.println("Valor de y = " + y);
		System.out.println("Valor de N = " + N);
		System.out.println("Valor de M = "+ M);
		
		// Operaciones entre x e y
		System.out.println("Suma de: x + y = " + (x + y));
		System.out.println("Diferencia de: x - y = " + (x - y));
		System.out.println("Producto de: x * y = " + (x * y ));
		System.out.println("Cociente de: x / y = " + (x / y));
		System.out.println("Resto de: x % y = " + (x % y));
		
		// Operaciones entre N y M
		System.out.println("Suma de: N + M = " + (N + M));
		System.out.println("Diferencia de: N - M = " + (N - M));
		System.out.println("Producto de: N * M = " + (N * M));
		System.out.println("Cociente de: N / M = " + (N / M));
		System.out.println("Resto de: N % M = " + (N % M));
		
		// Operacion entre X y N
		System.out.println("Suma de: x + M = " + (x + N));
		
		// Opereacion entre Y y M
		System.out.println("cociente de: y / M = " + (y / M));
		System.out.println("Resto de: y % M = " + (y % M));
		
		// Doble de cada variable
		System.out.println("Doble de: x = " + (x * 2));
		System.out.println("Doble de: y = " + (y * 2));
		System.out.println("Doble de: N = " + (N * 2));
		System.out.println("Doble de: M = " + (M * 2));
		
		//Suma de todas las variables
		System.out.println("Suma de todas la variables: x + y + N + M = " + (x + y + N +M));
		 
		// Producto de todas las variables
		System.out.println("Producto de todas las variables: x * y * N * M = " + (x * y * N * M));
		
		
	}
}

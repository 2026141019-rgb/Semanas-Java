package actividad_3;

public class B1_Ejercicio {

	public static void main(String[] args) {
		
		  int A = 3;
		  int B = 7;
		  int C = 9;
		  int D = 10;
		  
		  System.out.println("Antes del intercambio");
		  System.out.println("A = " + A);
		  System.out.println("B = " + B);
		  System.out.println("C = " + C);
		  System.out.println("D = " + D);
		  
		  int auxA = A;
		  int auxB = B;
		  int auxC = C;
		  int auxD = D;
		  
		  B = auxC;
		  C = auxA;
		  A = auxD;
		  D = auxB;
		  
		  System.out.println("Despues del intercambio");
		  System.out.println("A = " + D);
		  System.out.println("B = " + C);
		  System.out.println("C = " + A);
		  System.out.println("D = " + B);
	}
}

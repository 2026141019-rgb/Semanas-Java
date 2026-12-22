package actividad01_de_semana;

public class mayor_menor_igual_4 {
	
	public static void main(String[] args) {
		int n1, n2;
		boolean mayor,menor,igual;
		n1 = 15;
		n2 = 38;
		mayor = n1 > n2;
		menor = n1 < n2;
		igual = n1 == n2;
		System.out.println("Comparamos " + n1 + " y " + n2);
		System.out.println(n1 + " es mayor que " + n2 + " eso es " + mayor);
		System.out.println(n1 + " es menor que " + n2 + " eso es " + menor);
		System.out.println(n1 + " es igual que " + n2 + " eso es " + igual); 
		
	}

}

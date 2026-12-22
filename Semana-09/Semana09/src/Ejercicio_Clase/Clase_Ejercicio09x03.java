package Ejercicio_Clase;
import java.util.HashSet;
import java.util.Set;
public class Clase_Ejercicio09x03 {
	
	public static void main(String []args) {
		Set<String>numerosUnicos = new HashSet<>();
		
		numerosUnicos.add("8");
		numerosUnicos.add("10");
		numerosUnicos.add("8");
		
		numerosUnicos.add("9");
		numerosUnicos.add("7");
		numerosUnicos.add("8");
		numerosUnicos.add("10");
		numerosUnicos.add("8");
		
		System.out.println("¿Contiene a 8: " + numerosUnicos.contains(8));
		System.out.println("Números registrados: " + numerosUnicos);
	}

}

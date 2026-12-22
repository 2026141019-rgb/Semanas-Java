package Ejercicio_Clase;
import java.util.HashSet;
import java.util.Set;
public class Clase_Ejercicio09x02 {
	
	public static void main(String[] args) {    
        Set<String> usuariosUnicos = new HashSet<>();
        // 1. Agregar elementos
        usuariosUnicos.add("Ana");
        usuariosUnicos.add("Carlos");
        usuariosUnicos.add("Ana"); // Se ignora silenciosamente por ser duplicado
        usuariosUnicos.add("Juan");
        usuariosUnicos.add("Maria");
        usuariosUnicos.add("Ana");
        usuariosUnicos.add("Carlos");
        usuariosUnicos.add("Ana");
        // 2. Verificar existencia en O(1)
        System.out.println("¿Contiene a Ana?: " + usuariosUnicos.contains("Ana")); // true
        // 3. Imprimir (el orden no está garantizado)
        System.out.println("Usuarios registrados: " + usuariosUnicos);   
	}
}


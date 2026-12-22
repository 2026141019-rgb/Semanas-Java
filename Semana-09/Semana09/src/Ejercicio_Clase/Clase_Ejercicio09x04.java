package Ejercicio_Clase;
import java.util.HashMap;
import java.util.Map;
public class Clase_Ejercicio09x04 {

	public static void main(String[] args) {
		Map<String, Integer> edades = new HashMap<>();
        //Insertar elementos (clave, valor)
        edades.put("Juana", 17);
        edades.put("Carlos", 18);
        edades.put("Inez", 20);
        System.out.println("Edad de Ana: " + edades.get("Juana"));
        //Modificar un valor (clave duplicada reemplaza el valor previo)
        edades.put("Juana", 20);
        // Obtener un valor por clave
        System.out.println("Edad de Ana: " + edades.get("Juana"));
        edades.put("Juana", 13);
        System.out.println(edades);
	}
}

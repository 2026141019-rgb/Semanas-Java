package trabajo_En_Clase;
import java.util.ArrayDeque;
public class actividad01x04 {

	public static void main(String[] args) {

        ArrayDeque<String> trabajos = new ArrayDeque<>();

        trabajos.push("Pedro - Nota 12");
        trabajos.push("Ana - Nota 18");
        trabajos.push("Luis - Nota 15");
        trabajos.push("María - Nota 20");

        System.out.println("PILA DE TRABAJOS");

        while (!trabajos.isEmpty()) {
            System.out.println("Revisando: " + trabajos.pop());
        }
    }
}


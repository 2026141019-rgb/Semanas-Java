package trabajo_En_Clase;
import java.util.ArrayDeque;
public class actividad01x03 {

	public static void main(String[] args) {

        ArrayDeque<String> cola = new ArrayDeque<>();

        cola.offer("Juan - S/100");
        cola.offer("María - S/200");
        cola.offer("Pedro - S/150");
        cola.offer("Rosa - S/300");

        System.out.println("COLA DEL BANCO");

        while (!cola.isEmpty()) {
            System.out.println("Atendiendo: " + cola.poll());
        }
    }
}


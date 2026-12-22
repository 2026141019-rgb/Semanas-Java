package trabajo_En_Clase;
import java.util.ArrayDeque;
public class actividad01x01 {

	public static void main(String[] args) {

        ArrayDeque<String> tinka = new ArrayDeque<>();

        tinka.offer("Boleto 001");
        tinka.offer("Boleto 002");
        tinka.offer("Boleto 003");
        tinka.offer("Boleto 004");

        System.out.println("Boletos Registrados:");
        System.out.println(tinka);

        System.out.println("\nSorteando boletos:");

        while (!tinka.isEmpty()) {
            System.out.println("Sale -> " + tinka.poll());
        }
    }
}


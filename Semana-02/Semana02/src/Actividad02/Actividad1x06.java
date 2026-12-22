package Actividad02;
import java.util.Scanner;
public class Actividad1x06 {
	
    public static void main(String[] args) {
    	Scanner teclado = new Scanner(System.in);

        int chicos, chicas, total;
        double porcentajeChicos, porcentajeChicas;

        System.out.print("¿Número de Chicos? ");
        chicos = teclado.nextInt();

        System.out.print("¿Número de Chicas? ");
        chicas = teclado.nextInt();

        total = chicos + chicas;

        porcentajeChicos = (double) chicos / total * 100;
        porcentajeChicas = (double) chicas / total * 100;

        System.out.printf("Porcentaje de Chicos: %.2f%%%n", porcentajeChicos);
        System.out.printf("Porcentaje de Chicas: %.2f%%%n", porcentajeChicas);

        teclado.close();
    }


}

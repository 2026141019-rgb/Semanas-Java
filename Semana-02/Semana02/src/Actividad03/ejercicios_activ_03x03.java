package Actividad03;
import java.util.Scanner;
public class ejercicios_activ_03x03 {

	public static void main(String[] args) {
		
		Scanner teclado = new Scanner(System.in);
		
		double presion;
        double volumen;
        double temperatura;
        double masa;

        System.out.print("Ingrese la presión: ");
        presion = teclado.nextDouble();

        System.out.print("Ingrese el volumen: ");
        volumen = teclado.nextDouble();

        System.out.print("Ingrese la temperatura: ");
        temperatura = teclado.nextDouble();

        masa = (presion * volumen) / (0.37 * (temperatura + 460));

        System.out.println("La masa del aire es: " + masa);
		
	}
}

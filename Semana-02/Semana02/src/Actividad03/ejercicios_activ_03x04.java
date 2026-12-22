package Actividad03;
import java.util.Scanner;
public class ejercicios_activ_03x04 {
	
	public static void main(String[] args) {
		
		Scanner teclado = new Scanner(System.in);

        int edad;
        char sexo;
        double pulsaciones;

        System.out.print("Ingrese su edad: ");
        edad = teclado.nextInt();

        System.out.print("Ingrese su sexo (M = Masculino, F = Femenino): ");
        sexo = teclado.next().charAt(0);

        if (sexo == 'M' || sexo == 'm') {
            pulsaciones = (220 - edad) / 10.0;
        } else {
            pulsaciones = (210 - edad) / 10.0;
        }

        System.out.println("El número de pulsaciones cada 10 segundos es: "
                + pulsaciones);

	}

}

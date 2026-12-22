package Actividad02;
import java.util.Scanner;
public class Actividad1x04 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        double A, B;

        System.out.print("¿Número Real A? ");
        A = teclado.nextDouble();

        System.out.print("¿Número Real B? ");
        B = teclado.nextDouble();

        System.out.println();

        System.out.println(A + " + " + B + " = " + (A + B));
        System.out.println(A + " - " + B + " = " + (A - B));
        System.out.println(A + " * " + B + " = " + (A * B));
        System.out.println(A + " / " + B + " = " + (A / B));

        teclado.close();
    }
}
	
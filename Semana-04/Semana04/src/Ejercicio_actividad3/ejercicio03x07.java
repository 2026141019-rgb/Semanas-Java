package Ejercicio_actividad3;
import java.util.Scanner;
public class ejercicio03x07 {
    static void convertir(double r, double angulo) {
        double x = r * Math.cos(Math.toRadians(angulo));
        double y = r * Math.sin(Math.toRadians(angulo));

        System.out.println("x = " + x);
        System.out.println("y = " + y);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese radio: ");
        double r = sc.nextDouble();

        System.out.print("Ingrese ángulo: ");
        double angulo = sc.nextDouble();

        convertir(r, angulo);
        
    }
}

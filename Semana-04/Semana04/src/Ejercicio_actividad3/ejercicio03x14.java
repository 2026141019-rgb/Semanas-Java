package Ejercicio_actividad3;
import java.util.Scanner;
public class ejercicio03x14 {

	static double areaTriangulo(double a, double b, double c) {
        double p = (a + b + c) / 2;
        return Math.sqrt(p * (p - a) * (p - b) * (p - c));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese lado a: ");
        double a = sc.nextDouble();

        System.out.print("Ingrese lado b: ");
        double b = sc.nextDouble();

        System.out.print("Ingrese lado c: ");
        double c = sc.nextDouble();

        System.out.println("Área = " + areaTriangulo(a, b, c));
    }
}


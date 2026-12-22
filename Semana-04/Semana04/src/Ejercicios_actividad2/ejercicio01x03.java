package Ejercicios_actividad2;

import java.util.Scanner;

public class ejercicio01x03 {

    public static double fahrenheit(double c) {
        return (9.0 / 5) * c + 32;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese grados Celsius: ");
        double c = sc.nextDouble();

        System.out.println("Fahrenheit: " + fahrenheit(c));
    }
}
package Ejercicios_actividad2;

import java.util.Scanner;

public class ejercicio01x02 {

    public static boolean divide(int a, int b) {
        if (a != 0 && b % a == 0)
            return true;
        if (b != 0 && a % b == 0)
            return true;
        return false;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el primer numero: ");
        int a = sc.nextInt();

        System.out.print("Ingrese el segundo numero: ");
        int b = sc.nextInt();

        System.out.println("Resultado: " + divide(a, b));
    }
}
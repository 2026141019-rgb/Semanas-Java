package Ejercicios_actividad2;

import java.util.Scanner;

public class ejercicio01x01 {

    public static char positivo(int n) {
        if (n > 0)
            return 'P';
        else
            return 'N';
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese un numero: ");
        int n = sc.nextInt();

        System.out.println("Resultado: " + positivo(n));
    }
}
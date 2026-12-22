package Ejercicio05;
import java.util.Scanner;
public class ejercicio_exam_02 {


	static int suma(int n) {
        if (n == 0) {
            return 0;
        }
        return n + suma(n - 1);
    }

    public static void main(String[] args) {
        Scanner tecla = new Scanner(System.in);

        System.out.print("Ingrese un número: ");
        int n = tecla.nextInt();

        System.out.println("Resultado: " + suma(n));
    }
}

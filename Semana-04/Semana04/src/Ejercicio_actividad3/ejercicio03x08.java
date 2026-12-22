package Ejercicio_actividad3;
import java.util.Scanner;
public class ejercicio03x08 {
	
    static void factoresPrimos(int n) {
        for (int i = 2; i <= n; i++) {
            while (n % i == 0) {
                System.out.print(i + " ");
                n = n / i;
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese un número positivo: ");
        int n = sc.nextInt();

        System.out.print("Factores primos: ");
        factoresPrimos(n);
    }
}



package TPyED05_ejecicios_actividad02;
import java.util.Scanner;
public class ejercicio19x01 {

	static long factorial(int n) {
        if (n <= 1)
            return 1;
        return n * factorial(n - 1);
    }

    static long combinaciones(int m, int n) {
        return factorial(m) /
               (factorial(n) * factorial(m - n));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese m: ");
        int m = sc.nextInt();

        System.out.print("Ingrese n: ");
        int n = sc.nextInt();

        if (m >= 0 && n >= 0 && n <= m) {
            System.out.println("Combinaciones: "
                    + combinaciones(m, n));
        } else {
            System.out.println("Datos no validos.");
        }

        sc.close();
    }
}
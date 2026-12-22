package Act09_AED_Func;
import java.util.Scanner;
public class Actividad1x06 {
	
	public static int contarNumeroDivisores(int n) {
		int c = 0;
        for (int i = 1; i <= n; i++)
            if (n % i == 0) c++;
        return c;
    }

    public static boolean esPrimo(int n) {
        return n > 1 && contarNumeroDivisores(n) == 2;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("¿Número Inicial? ");
        int inicio = sc.nextInt();

        System.out.print("¿Número Final? ");
        int fin = sc.nextInt();

        if (inicio > 0 && fin > 0 && inicio <= fin) {

            int cantidad = 0;

            for (int i = inicio; i <= fin; i++) {
                if (esPrimo(i)) {
                    System.out.print(i + " ");
                    cantidad++;
                }
            }

            System.out.println("\nNúmero de Primos: " + cantidad);

        } else {
            System.out.println(
                "El número inicial debe ser menor o igual que el número final."
            );
        }
	}
}

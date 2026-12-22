package TPyED05_ejecicios_actividad02;
import java.util.Scanner;
public class ejercicio19x07 {

	static String convertir(int n, int b) {
        if (n < b)
            return n < 10 ? "" + n : "" + (char)('A' + n - 10);

        return convertir(n / b, b)
                + convertir(n % b, b);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese un numero decimal: ");
        int n = sc.nextInt();

        System.out.print("Ingrese la base (8 a 16): ");
        int b = sc.nextInt();

        if (n >= 0 && b >= 8 && b <= 16)
            System.out.println("Resultado: " + convertir(n, b));
        else
            System.out.println("Datos no validos.");

        sc.close();
    }
}
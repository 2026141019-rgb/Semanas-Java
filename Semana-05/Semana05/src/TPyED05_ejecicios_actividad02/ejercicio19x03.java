package TPyED05_ejecicios_actividad02;
import java.util.Scanner;
public class ejercicio19x03 {

	static int sumaDigitos(int n) {
        if (n < 10)
            return n;

        return n % 10 + sumaDigitos(n / 10);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Cantidad de numeros: ");
        int cantidad = sc.nextInt();

        int mayorNumero = 0;
        int mayorSuma = -1;

        for (int i = 1; i <= cantidad; i++) {
            System.out.print("Ingrese un numero positivo: ");
            int numero = sc.nextInt();

            int suma = sumaDigitos(numero);
            System.out.println("Suma de digitos: " + suma);

            if (numero > 0 && suma > mayorSuma) {
                mayorSuma = suma;
                mayorNumero = numero;
            }
        }

        System.out.println("Numero con mayor suma: " + mayorNumero);
        System.out.println("Mayor suma de digitos: " + mayorSuma);

        sc.close();
    }
}
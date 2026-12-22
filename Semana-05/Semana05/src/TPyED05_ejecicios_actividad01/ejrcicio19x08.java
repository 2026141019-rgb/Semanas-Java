package TPyED05_ejecicios_actividad01;

public class ejrcicio19x08 {

	static long f(int n) {
        if (n == 0 || n == 1)
            return 1;
        else if (n % 2 == 0)
            return 2 + f(n - 1);
        else
            return 3 + f(n - 2);
    }

    public static void main(String[] args) {
        System.out.println("Resultado: " + f(8));
    }
}
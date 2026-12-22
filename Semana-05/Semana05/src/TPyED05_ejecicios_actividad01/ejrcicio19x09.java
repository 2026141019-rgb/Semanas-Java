package TPyED05_ejecicios_actividad01;

public class ejrcicio19x09 {


    static int f(int n) {
        if (n == 0)
            return 1;
        else if (n == 1)
            return 2;
        else
            return 2 * f(n - 2) + f(n - 1);
    }

    public static void main(String[] args) {
        System.out.println("Resultado: " + f(7));
    }
}
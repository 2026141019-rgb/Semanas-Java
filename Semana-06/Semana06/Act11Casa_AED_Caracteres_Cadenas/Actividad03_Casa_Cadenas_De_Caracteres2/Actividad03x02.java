package Actividad03_Casa_Cadenas_De_Caracteres2;
import java.util.Scanner;
public class Actividad03x02 {

    public static boolean esValido(String codigo) {
        if (codigo.length() != 8) {
            return false;
        }

        char categoria = codigo.charAt(0);
        char estado = codigo.charAt(5);

        if (categoria != 'A' && categoria != 'B' && categoria != 'C') {
            return false;
        }

        for (int i = 1; i <= 4; i++) {
            if (!Character.isDigit(codigo.charAt(i))) {
                return false;
            }
        }

        int anio = Integer.parseInt(codigo.substring(1, 5));

        return anio >= 1980 && anio <= 2020
                && (estado == '1' || estado == '0');
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int validos = 0;
        int activosA = 0, inactivosA = 0;
        int activosB = 0, inactivosB = 0;
        int activosC = 0, inactivosC = 0;

        for (int i = 1; i <= 10; i++) {
            System.out.print("¿Codigo de Producto " + i + "? ");
            String codigo = sc.nextLine();

            if (esValido(codigo)) {
                System.out.println("El Codigo de Producto es valido.");
                validos++;

                char categoria = codigo.charAt(0);
                char estado = codigo.charAt(5);

                if (categoria == 'A' && estado == '1') {
                    activosA++;
                } else if (categoria == 'A' && estado == '0') {
                    inactivosA++;
                } else if (categoria == 'B' && estado == '1') {
                    activosB++;
                } else if (categoria == 'B' && estado == '0') {
                    inactivosB++;
                } else if (categoria == 'C' && estado == '1') {
                    activosC++;
                } else {
                    inactivosC++;
                }

            } else {
                System.out.println("El Codigo de Producto no es valido.");
            }
        }

        System.out.println("\nCodigos Validos: " + validos);
        System.out.println("Productos Activos en Categoria A: " + activosA);
        System.out.println("Productos Inactivos en Categoria A: " + inactivosA);
        System.out.println("Productos Activos en Categoria B: " + activosB);
        System.out.println("Productos Inactivos en Categoria B: " + inactivosB);
        System.out.println("Productos Activos en Categoria C: " + activosC);
        System.out.println("Productos Inactivos en Categoria C: " + inactivosC);

    }
}
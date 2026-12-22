package Actividad03_Casa_Cadenas_De_Caracteres2;
import java.util.Scanner;

public class Actividad03x01 {

    public static boolean esValido(String codigo) {
        if (codigo.length() != 6) {
            return false;
        }

        for (int i = 0; i < 4; i++) {
            if (!Character.isDigit(codigo.charAt(i))) {
                return false;
            }
        }

        int anio = Integer.parseInt(codigo.substring(0, 4));

        return anio >= 1990 && anio <= 1995
                && (codigo.charAt(4) == '1' || codigo.charAt(4) == '2')
                && (codigo.charAt(5) == 'H' || codigo.charAt(5) == 'M');
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int validos = 0;
        int hombres1 = 0, mujeres1 = 0;
        int hombres2 = 0, mujeres2 = 0;

        String codigo;

        do {
            System.out.print("¿Codigo de Alumno (000000 para salir)? ");
            codigo = sc.nextLine();

            if (codigo.equals("000000")) {
                break;
            }

            if (esValido(codigo)) {
                System.out.println("El Codigo de Alumno es valido.");
                validos++;

                char curso = codigo.charAt(4);
                char sexo = codigo.charAt(5);

                if (curso == '1' && sexo == 'H') {
                    hombres1++;
                } else if (curso == '1' && sexo == 'M') {
                    mujeres1++;
                } else if (curso == '2' && sexo == 'H') {
                    hombres2++;
                } else {
                    mujeres2++;
                }

            } else {
                System.out.println("El Codigo de Alumno no es valido.");
            }

        } while (true);

        System.out.println("\nCodigos Validos: " + validos);
        System.out.println("Alumnos Hombres en Primero: " + hombres1);
        System.out.println("Alumnas Mujeres en Primero: " + mujeres1);
        System.out.println("Alumnos Hombres en Segundo: " + hombres2);
        System.out.println("Alumnas Mujeres en Segundo: " + mujeres2);

        sc.close();
    }
}
package Actividad02_Matrices;
import java.util.Scanner;
import java.util.Random;
import java.util.Locale;
public class Actividad02x04 {

    public static double[][] generarMatrizAleatoria(int filas, int columnas, double min, double max) {
        double[][] m = new double[filas][columnas];
        Random r = new Random();

        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                m[i][j] = min + r.nextDouble() * (max - min);
            }
        }
        return m;
    }

    public static void escribirMatriz(double[][] m) {
        for (int i = 0; i < m.length; i++) {
            System.out.print("[");
            for (int j = 0; j < m[i].length; j++) {
                System.out.printf(Locale.GERMANY, "%5.2f", m[i][j]);
                if (j < m[i].length - 1) {
                    System.out.print("; ");
                }
            }
            System.out.println("]");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int alumnos, asignaturas;

        do {
            System.out.print("¿Número de Alumnos? ");
            alumnos = sc.nextInt();
        } while (alumnos <= 0);

        do {
            System.out.print("¿Número de Asignaturas? ");
            asignaturas = sc.nextInt();
        } while (asignaturas <= 0);

        double[][] notas = generarMatrizAleatoria(
            alumnos, asignaturas, 0.0, 10.0);

        int opcion;

        do {
            System.out.println("\n(0) Salir del programa.");
            System.out.println("(1) Visualizar la matriz de notas.");
            System.out.println("(2) Calcular la media de un alumno.");
            System.out.println("(3) Calcular la media de una asignatura.");
            System.out.print("¿Opción (0-3)? ");
            opcion = sc.nextInt();

            if (opcion < 0 || opcion > 3) {
                System.out.println(
                    "La opción de menú debe estar comprendida entre 0 y 3.");
            } else if (opcion == 1) {
                System.out.println("MATRIZ DE NOTAS:");
                escribirMatriz(notas);

            } else if (opcion == 2) {
                int alumno;

                do {
                    System.out.print("¿Alumno? ");
                    alumno = sc.nextInt();

                    if (alumno < 0 || alumno >= alumnos) {
                        System.out.println("El alumno debe estar comprendido entre 0 y "
                                           + (alumnos - 1) + ".");
                    }
                } while (alumno < 0 || alumno >= alumnos);

                double suma = 0;

                for (int j = 0; j < asignaturas; j++) {
                    suma += notas[alumno][j];
                }

                System.out.printf(Locale.GERMANY,
                    "Media del Alumno %d: %.2f%n",
                    alumno, suma / asignaturas);

            } else if (opcion == 3) {
                int asignatura;

                do {
                    System.out.print("¿Asignatura? ");
                    asignatura = sc.nextInt();

                    if (asignatura < 0 || asignatura >= asignaturas) {
                        System.out.println(
                            "La asignatura debe estar comprendida entre 0 y "
                            + (asignaturas - 1) + ".");
                    }
                } while (asignatura < 0 || asignatura >= asignaturas);

                double suma = 0;

                for (int i = 0; i < alumnos; i++) {
                    suma += notas[i][asignatura];
                }

                System.out.printf(Locale.GERMANY,
                    "Media de la Asignatura %d: %.2f%n",
                    asignatura, suma / alumnos);
            }

        } while (opcion != 0);

    }
}
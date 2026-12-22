package Actividad02_Matrices;
import java.util.Random;

public class Actividad02x02 {

    public static void generarMatrizAleatoria(int[][] m, int min, int max) {
        Random r = new Random();

        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[i].length; j++) {
                m[i][j] = r.nextInt(max - min + 1) + min;
            }
        }
    }

    public static void escribirMatriz(int[][] m) {
        for (int i = 0; i < m.length; i++) {
            System.out.print("[");
            for (int j = 0; j < m[i].length; j++) {
                System.out.printf("%3d", m[i][j]);
                if (j < m[i].length - 1) {
                    System.out.print(", ");
                }
            }
            System.out.println("]");
        }
    }

    public static void main(String[] args) {
        int[][] matriz = new int[8][8];

        generarMatrizAleatoria(matriz, 1, 100);

        System.out.println("MATRIZ:");
        escribirMatriz(matriz);

        for (int i = 0; i < 8; i++) {
            int suma = 0;
            for (int j = 0; j < 8; j++) {
                suma += matriz[i][j];
            }
            System.out.println("Suma de Fila " + i + ": " + suma);
        }

        for (int j = 0; j < 8; j++) {
            int suma = 0;
            for (int i = 0; i < 8; i++) {
                suma += matriz[i][j];
            }
            System.out.println("Suma de Columna " + j + ": " + suma);
        }
    }
}
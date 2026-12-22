package Actividad02_Matrices;
import java.util.Random;
import java.util.Scanner;
public class Actividad02x03 {

    public static int[][] generarMatrizAleatoria(int filas, int columnas, int min, int max) {
        int[][] m = new int[filas][columnas];
        Random r = new Random();

        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                m[i][j] = r.nextInt(max - min + 1) + min;
            }
        }

        return m;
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
        Scanner sc = new Scanner(System.in);

        int[][] matriz = generarMatrizAleatoria(8, 8, 1, 100);

        System.out.println("MATRIZ ANTES DE INTERCAMBIAR DOS FILAS:");
        escribirMatriz(matriz);

        int fila1, fila2;

        do {
            System.out.print("¿Fila 1? ");
            fila1 = sc.nextInt();

            if (fila1 < 0 || fila1 > 7) {
                System.out.println("La fila debe estar comprendida entre 0 y 7.");
            }
        } while (fila1 < 0 || fila1 > 7);

        do {
            System.out.print("¿Fila 2? ");
            fila2 = sc.nextInt();

            if (fila2 < 0 || fila2 > 7) {
                System.out.println("La fila debe estar comprendida entre 0 y 7.");
            }
        } while (fila2 < 0 || fila2 > 7);

        for (int j = 0; j < 8; j++) {
            int auxiliar = matriz[fila1][j];
            matriz[fila1][j] = matriz[fila2][j];
            matriz[fila2][j] = auxiliar;
        }

        System.out.println("\nMATRIZ DESPUÉS DE INTERCAMBIAR DOS FILAS:");
        escribirMatriz(matriz);

        sc.close();
    }
}
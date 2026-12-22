package Actividad02_Matrices;
import java.util.Scanner;
public class Actividad02x01 {

    public static void leerMatriz(int[][] m, Scanner sc) {
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                System.out.print("¿Número Entero (" + i + "," + j + ")? ");
                m[i][j] = sc.nextInt();
            }
        }
    }

    public static void escribirMatriz(int[][] m) {
        for (int i = 0; i < 4; i++) {
            System.out.print("[");
            for (int j = 0; j < 4; j++) {
                System.out.print(m[i][j]);
                if (j < 3) {
                    System.out.print(", ");
                }
            }
            System.out.println("]");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] matriz = new int[4][4];

        leerMatriz(matriz, sc);

        int minimo = matriz[0][0];
        int maximo = matriz[0][0];
        int filaMin = 0, columnaMin = 0;
        int filaMax = 0, columnaMax = 0;

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                if (matriz[i][j] < minimo) {
                    minimo = matriz[i][j];
                    filaMin = i;
                    columnaMin = j;
                }

                if (matriz[i][j] > maximo) {
                    maximo = matriz[i][j];
                    filaMax = i;
                    columnaMax = j;
                }
            }
        }

        System.out.println("\nMATRIZ:");
        escribirMatriz(matriz);

        System.out.println("Mínimo: " + minimo);
        System.out.println("Primera Posición del Mínimo: (" 
                           + filaMin + "," + columnaMin + ")");

        System.out.println("Máximo: " + maximo);
        System.out.println("Primera Posición del Máximo: (" 
                           + filaMax + "," + columnaMax + ")");

    }
}
package Actividad_Casa;
import java.util.Scanner;
import java.util.Random;
public class Actividad_COLAS_02x01 {

	static class ColaCircular {
        int[] datos = new int[100];
        int frente = 0;
        int finalCola = -1;
        int cantidad = 0;

        void insertar(int numero) {
            if (cantidad < datos.length) {
                finalCola = (finalCola + 1) % datos.length;
                datos[finalCola] = numero;
                cantidad++;
            }
        }

        int obtener(int posicion) {
            return datos[(frente + posicion) % datos.length];
        }

        int tamanio() {
            return cantidad;
        }
    }

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        Random aleatorio = new Random();

        ColaCircular original = new ColaCircular();
        ColaCircular negativos = new ColaCircular();

        for (int i = 0; i < 100; i++) {
            int numero = aleatorio.nextInt(51) - 25;
            original.insertar(numero);
        }

        System.out.println("COLA ORIGINAL:");

        for (int i = 0; i < original.tamanio(); i++) {
            System.out.print(original.obtener(i) + " ");
        }

        System.out.print("\n\nDesea crear una cola de negativos? (1=Si, 0=No): ");
        int respuesta = teclado.nextInt();

        if (respuesta == 1) {

            for (int i = 0; i < original.tamanio(); i++) {
                int numero = original.obtener(i);

                if (numero < 0) {
                    negativos.insertar(numero);
                }
            }
            
            System.out.println("\nCOLA DE NEGATIVOS:");

            if (negativos.tamanio() == 0) {
                System.out.println("No hay numeros negativos.");
            } else {
                for (int i = 0; i < negativos.tamanio(); i++) {
                    System.out.print(negativos.obtener(i) + " ");
                }
            }

        } else {
            System.out.println("No se creo la segunda cola.");
        }

        teclado.close();
    }
}

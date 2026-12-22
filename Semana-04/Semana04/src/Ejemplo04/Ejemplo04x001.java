package Ejemplo04;

public class Ejemplo04x001 {

	  // Crear un arreglo
    public static int[] poblarArreglo(int longitud) {
        int[] arreglo = new int[longitud];

        for (int i = 0; i < longitud; i++) {
            arreglo[i] = 45;
        }

        return arreglo;
    }

    // 1. Complejidad constante O(1)
    public static void ejecucionConstante(int[] arreglo) {
        long inicio = System.nanoTime();

        // Acceso directo por índice
        int primero = arreglo[0];

        double tiempo = (System.nanoTime() - inicio) / 1_000_000.0;

        System.out.printf(
            "O(1) -> Tiempo: %.4f ms | Elementos: %d | Operaciones: 1%n",
            tiempo, arreglo.length
        );
    }

    // 2. Complejidad logarítmica O(log n)
    public static int ejecucionLogaritmica(int[] arreglo, int paso) {
        long inicio = System.nanoTime();
        int contador = 0;

        // El índice se multiplica en cada iteración
        for (int i = 1; i < arreglo.length; i *= paso) {
            contador++;
        }

        double tiempo = (System.nanoTime() - inicio) / 1_000_000.0;

        System.out.printf(
            "O(log n) -> Tiempo: %.4f ms | Elementos: %d | Operaciones: %d%n",
            tiempo, arreglo.length, contador
        );

        return contador;
    }

    // 3. Complejidad lineal O(n)
    public static int ejecucionLineal(int[] arreglo) {
        long inicio = System.nanoTime();
        int contador = 0;

        // Se recorre cada elemento
        for (int i = 0; i < arreglo.length; i++) {
            contador++;
        }

        double tiempo = (System.nanoTime() - inicio) / 1_000_000.0;

        System.out.printf(
            "O(n) -> Tiempo: %.4f ms | Elementos: %d | Operaciones: %d%n",
            tiempo, arreglo.length, contador
        );

        return contador;
    }

    // 4. Complejidad cuadrática O(n²)
    public static int ejecucionCuadratica(int[] arreglo) {
        long inicio = System.nanoTime();
        int contador = 0;

        // Bucle anidado
        for (int i = 0; i < arreglo.length; i++) {
            for (int j = 0; j < arreglo.length; j++) {
                contador++;
            }
        }

        double tiempo = (System.nanoTime() - inicio) / 1_000_000.0;

        System.out.printf(
            "O(n²) -> Tiempo: %.4f ms | Elementos: %d | Operaciones: %d%n",
            tiempo, arreglo.length, contador
        );

        return contador;
    }

    // Programa principal
    public static void main(String[] args) {

        System.out.println("--- PRUEBAS DE COMPLEJIDAD TEMPORAL ---");

        int n = 1000;

        int[] arreglo = poblarArreglo(n);

        ejecucionConstante(arreglo);
        ejecucionLogaritmica(arreglo, 2);
        ejecucionLineal(arreglo);
        ejecucionCuadratica(arreglo);
    }
}


package Ejemplo04;

public class Ejemplo04 {

	 // Método auxiliar para poblar el arreglo con "longitud" elementos
    private static int[] poblarArreglo(int longitud) {
        int[] arreglo = new int[longitud];

        for (int i = 0; i < longitud; i++) {
            arreglo[i] = i;
        }

        return arreglo;
    }

    // 1. Complejidad Constante: O(1)
    public static void ejecucionConstante(int longitud) {
        int[] arreglo = poblarArreglo(longitud);
        long inicio = System.nanoTime();

        // Operación elemental única: acceso directo por índice
        int primero = arreglo[0];

        double tiempoTranscurrido =
                (System.nanoTime() - inicio) / 1_000_000.0;

        System.out.printf(
                "O(1) => Tiempo: %8.4f ms | Elementos: %-10d | Operaciones: 1\n",
                tiempoTranscurrido, longitud);
    }

    // 2. Complejidad Logarítmica: O(log n)
    public static int ejecucionLogaritmica(int[] arreglo, int paso) {
        long inicio = System.nanoTime();
        int contador = 0;

        // El índice se multiplica por "paso" en cada iteración
        for (int i = 1; i < arreglo.length; i *= paso) {
            contador++;
        }

        double tiempoTranscurrido =
                (System.nanoTime() - inicio) / 1_000_000.0;

        System.out.printf(
                "O(logn) => Tiempo: %8.4f ms | Elementos: %-10d | Operaciones: %d\n",
                tiempoTranscurrido, arreglo.length, contador);

        return contador;
    }

    // 3. Complejidad Lineal: O(n)
    public static int ejecucionLineal(int[] arreglo) {
        long inicio = System.nanoTime();
        int contador = 0;

        // Se recorre secuencialmente elemento por elemento
        for (int i = 0; i < arreglo.length; i++) {
            contador++;
        }

        double tiempoTranscurrido =
                (System.nanoTime() - inicio) / 1_000_000.0;

        System.out.printf(
                "O(n) => Tiempo: %8.4f ms | Elementos: %-10d | Operaciones: %d\n",
                tiempoTranscurrido, arreglo.length, contador);

        return contador;
    }

    // 4. Complejidad Cuadrática: O(n²)
    public static int ejecucionCuadratica(int[] arreglo) {
        long inicio = System.nanoTime();
        int contador = 0;

        // Doble bucle anidado
        for (int i = 0; i < arreglo.length; i++) {
            for (int j = 0; j < arreglo.length; j++) {
                contador++;
            }
        }

        double tiempoTranscurrido =
                (System.nanoTime() - inicio) / 1_000_000.0;

        System.out.printf(
                "O(n²) => Tiempo: %8.4f ms | Elementos: %-10d | Operaciones: %d\n",
                tiempoTranscurrido, arreglo.length, contador);

        return contador;
    }

    public static void main(String[] args) {

        System.out.println("--- PRUEBAS DE COMPLEJIDAD TEMPORAL ---");

        int[] arreglo = poblarArreglo(5000);

        ejecucionConstante(5000);
        ejecucionLogaritmica(arreglo, 2);
        ejecucionLineal(arreglo);
        ejecucionCuadratica(arreglo);
    }
}


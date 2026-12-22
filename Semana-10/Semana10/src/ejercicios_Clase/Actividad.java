package ejercicios_Clase;

public class Actividad {
	
	public static void main(String[] args) {

        int[] xA = {8, -5, 8, 3, 8, 7, 4, 8, 1, 8, 9, 8};
        int buscado = 8;

        System.out.print("Indices encontrados: [");

        boolean primero = true;

        for (int i = 0; i < xA.length; i++) {
            if (xA[i] == buscado) {
                if (!primero) System.out.print(", ");
                System.out.print(i);
                primero = false;
            }
        }

        System.out.println("]");
    }
}


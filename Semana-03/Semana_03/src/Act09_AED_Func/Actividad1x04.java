package Act09_AED_Func;
import java.util.Scanner;
public class Actividad1x04 {
	 // Función para calcular una potencia
    public static int elevar(int base, int exponente) {
    	  int resultado = 1;

          for (int i = 1; i <= exponente; i++) {
              resultado = resultado * base;
          }

          return resultado;
      }

      public static void main(String[] args) {

          Scanner teclado = new Scanner(System.in);

          for (int base = 1; base <= 9; base++) {

              for (int exponente = 2; exponente <= 6; exponente++) {

                  int resultado = elevar(base, exponente);

                  System.out.printf("%d ^ %d = %6d   ",
                          base, exponente, resultado);
              }

              System.out.println();
          }
    }
}

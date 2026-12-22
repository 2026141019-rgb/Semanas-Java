package Act09_AED_Func;
import java.util.Scanner;
public class Actividad1x03 {
	 // Función para invertir un número
    public static int invertir(int numero) {
    	 int invertido = 0;

         while (numero > 0) {
             int digito = numero % 10;
             invertido = invertido * 10 + digito;
             numero = numero / 10;
         }

         return invertido;
     }

     public static void main(String[] args) {

         Scanner teclado = new Scanner(System.in);

         System.out.print("¿Número Inicial? ");
         int numeroInicial = teclado.nextInt();

         System.out.print("¿Número Final? ");
         int numeroFinal = teclado.nextInt();

         if (numeroInicial > 0 && numeroFinal > 0) {

             if (numeroInicial <= numeroFinal) {

                 int cantidad = 0;

                 for (int numero = numeroInicial; numero <= numeroFinal; numero++) {

                     if (numero == invertir(numero)) {
                         System.out.print(numero + " ");
                         cantidad++;
                     }
                 }

                 System.out.println();
                 System.out.println("Número de Capicúas: " + cantidad);

             } else {
                 System.out.println(
                     "El número inicial debe ser menor o igual que el número final."
                 );
             }

         } else {
             System.out.println("Los números deben ser positivos.");
         }
    }
}

package activida01;
import java.util.Scanner;
public class ejercicio03x01 {

    public static void main(String[] args) { 
    	  Scanner teclado = new Scanner(System.in);
          
          int numero;
          int factorial = 1;
          
          System.out.print("Ingrese un numero: ");
          numero = teclado.nextInt();
          
          for (int i = 1; i <= numero; i++) {
              factorial = factorial * i;
          }
          
          System.out.println("El factorial de " + numero + " es: " + factorial);
    }
    	   
}

package Actividad03;
import java.util.Scanner;
public class ejercicios_activ_03x02 {

    public static void main(String[] args) {
    	
        Scanner teclado = new Scanner(System.in);
        
        double numero;
        double absoluto;
        
        System.out.print("Ingrese un número: ");
        numero = teclado.nextDouble();
        
        if (numero < 0) {
            absoluto = numero * -1;
        } else {
            absoluto = numero;
        }

        System.out.println("El valor absoluto es: " + absoluto);

    }

}

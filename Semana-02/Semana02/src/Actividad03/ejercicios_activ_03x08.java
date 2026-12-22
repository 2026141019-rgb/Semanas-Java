package Actividad03;
import java.util.Scanner;
public class ejercicios_activ_03x08 {

    public static void main(String[] args) {
    	
    	 Scanner teclado = new Scanner(System.in);
    	 
    	 double lunes;
         double miercoles;
         double viernes;
         double promedio;

         System.out.print("Ingrese el tiempo del lunes: ");
         lunes = teclado.nextDouble();

         System.out.print("Ingrese el tiempo del miercoles: ");
         miercoles = teclado.nextDouble();

         System.out.print("Ingrese el tiempo del viernes: ");
         viernes = teclado.nextDouble();

         promedio = (lunes + miercoles + viernes) / 3;

         System.out.println("El tiempo promedio es: " + promedio);
    }

}

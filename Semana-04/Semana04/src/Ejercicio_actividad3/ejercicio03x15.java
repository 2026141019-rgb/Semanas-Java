package Ejercicio_actividad3;
import java.util.Scanner;
public class ejercicio03x15 {

	 static String diaSemana(char letra) {
		 switch (letra) {
         case 'L': return "Lunes";
         case 'M': return "Martes";
         case 'X': return "Miércoles";
         case 'J': return "Jueves";
         case 'V': return "Viernes";
         case 'S': return "Sábado";
         case 'D': return "Domingo";
         default: return "Letra no válida";
     }
 }
	 static int diasMes(int mes, int año) {
	        switch (mes) {
	            case 2:
	                if ((año % 400 == 0) || (año % 4 == 0 && año % 100 != 0))
	                    return 29;
	                else
	                    return 28;

	            case 4:
	            case 6:
	            case 9:
	            case 11:
	                return 30;

	            case 1:
	            case 3:
	            case 5:
	            case 7:
	            case 8:
	            case 10:
	            case 12:
	                return 31;

	            default:
	                return 0;
	        }
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Ingrese la letra inicial del día: ");
	        char letra = sc.next().charAt(0);

	        System.out.println("Día: " + diaSemana(letra));

	        System.out.print("Ingrese el mes: ");
	        int mes = sc.nextInt();

	        System.out.print("Ingrese el año: ");
	        int año = sc.nextInt();

	        System.out.println("Días del mes: " + diasMes(mes, año));
	    }
	}
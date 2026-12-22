package Ejercicio_actividad3;
import java.util.Scanner;
public class ejercicio03x16 {

	  static int valor(char c) {
	        switch (c) {
	            case 'I': return 1;
	            case 'V': return 5;
	            case 'X': return 10;
	            case 'L': return 50;
	            case 'C': return 100;
	            case 'D': return 500;
	            case 'M': return 1000;
	            default: return 0;
	        }
	    }
	    static int romanoArabigo(String romano) {
	        int total = 0;
	        
	        for (int i = 0; i < romano.length(); i++) {
	            int actual = valor(romano.charAt(i));
	            
	            if (i + 1 < romano.length() &&
	                    actual < valor(romano.charAt(i + 1))) {
	                    total -= actual;
	                } else {
	                    total += actual;
	                }
	            }

	            return total;
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Ingrese número romano (máximo 10 caracteres): ");
	        String romano = sc.nextLine().toUpperCase();

	        if (romano.length() > 10) {
	            System.out.println("El número supera los 10 caracteres.");
	            return;
	        }

	        System.out.println("Romano: " + romano);
	        System.out.println("Arábigo: " + romanoArabigo(romano));
	    }
	}
	            

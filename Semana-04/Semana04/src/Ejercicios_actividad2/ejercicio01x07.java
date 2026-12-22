package Ejercicios_actividad2;
import java.util.Scanner;
public class ejercicio01x07 {
	
	   static double circulo(double r) {
	        return Math.PI * r * r;
	    }

	    static double cuadrado(double l) {
	        return l * l;
	    }

	    static double rectangulo(double b, double h) {
	        return b * h;
	    }

	    static double triangulo(double b, double h) {
	        return b * h / 2;
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.println("1.Circulo  2.Cuadrado  3.Rectangulo  4.Triangulo");
	        System.out.print("Elija una figura: ");
	        int op = sc.nextInt();

	        if (op == 1) {
	            System.out.print("Radio: ");
	            System.out.println("Area: " + circulo(sc.nextDouble()));
	        } else if (op == 2) {
	            System.out.print("Lado: ");
	            System.out.println("Area: " + cuadrado(sc.nextDouble()));
	        } else {
	            System.out.print("Base: ");
	            double b = sc.nextDouble();
	            System.out.print("Altura: ");
	            double h = sc.nextDouble();

	            if (op == 3)
	                System.out.println("Area: " + rectangulo(b, h));
	            else if (op == 4)
	                System.out.println("Area: " + triangulo(b, h));
	        }
	    }
	}
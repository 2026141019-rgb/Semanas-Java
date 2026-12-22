package Ejercicio_actividad3;
import java.util.Scanner;
public class ejercicio03x04 {

    static double areaCirculo(double radio) {
        return Math.PI * radio * radio;
    }

    static double areaCuadrado(double lado) {
        return lado * lado;
    }

    static double areaRectangulo(double base, double altura) {
        return base * altura;
    }

    static double areaTriangulo(double base, double altura) {
        return (base * altura) / 2;
    }

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.println("1. Círculo");
        System.out.println("2. Cuadrado");
        System.out.println("3. Rectángulo");
        System.out.println("4. Triángulo");
        System.out.print("Elija una figura: ");
        int opcion = teclado.nextInt();

        double resultado;

        switch (opcion) {
            case 1:
                System.out.print("Ingrese el radio: ");
                double radio = teclado.nextDouble();
                resultado = areaCirculo(radio);
                break;

            case 2:
                System.out.print("Ingrese el lado: ");
                double lado = teclado.nextDouble();
                resultado = areaCuadrado(lado);
                break;

            case 3:
                System.out.print("Ingrese la base: ");
                double baseR = teclado.nextDouble();
                System.out.print("Ingrese la altura: ");
                double alturaR = teclado.nextDouble();
                resultado = areaRectangulo(baseR, alturaR);
                break;

            case 4:
                System.out.print("Ingrese la base: ");
                double baseT = teclado.nextDouble();
                System.out.print("Ingrese la altura: ");
                double alturaT = teclado.nextDouble();
                resultado = areaTriangulo(baseT, alturaT);
                break;

            default:
                System.out.println("Opción no válida");
                return;
        }

        System.out.println("Área = " + resultado);
    }
}


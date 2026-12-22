package Actividad03;
import java.util.Scanner;
public class ejercicios_activ_03x07 {

	public static void main(String[] args) {
		
		Scanner teclado = new Scanner(System.in);

        double precioCompra;
        double ganancia;
        double precioVenta;

        System.out.print("Ingrese el precio de compra: ");
        precioCompra = teclado.nextDouble();

        ganancia = precioCompra * 0.30;

        precioVenta = precioCompra + ganancia;

        System.out.println("La ganancia es: " + ganancia);
        System.out.println("El precio de venta es: " + precioVenta);
	}
}

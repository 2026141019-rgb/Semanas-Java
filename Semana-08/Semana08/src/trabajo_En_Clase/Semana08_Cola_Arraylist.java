package trabajo_En_Clase;
import java.util.Scanner;
import java.util.ArrayList;
public class Semana08_Cola_Arraylist {

	public static void menu() {
		System.out.println("Menu de Opciones COLAS");
		System.out.println("==== == ======== =====");
		System.out.println("1. Agregar elemento a la Cola");
		System.out.println("2. Eliminar elemento de la Cola");
		System.out.println("3. Mostrar Elemento de la Cola");
		System.out.println("4. Mostrar Toda la Cola");		
		System.out.println("5. Salir");		
		System.out.print("Elija opcion <1-5> ");		
	}
	public static void main(String[] args) {
		Scanner teclado=new Scanner(System.in);
		ArrayList<Integer> xCola=new ArrayList<>();
		int opc,xelem;
		do {
			menu();
			opc=teclado.nextInt();
			switch(opc) {
			case 1:
				System.out.println("Ingrese elemento ");
				xelem=teclado.nextInt();
				xCola.add(xelem);
				System.out.println(xCola);
				break;
			case 2:
				xCola.removeFirst();
				System.out.println(xCola);
				break;
			case 3:
				if (!xCola.isEmpty())
					System.out.println(xCola.getFirst());
				else
					System.out.println("La cola esta vacia");
				break;
			case 4:
				System.out.println(xCola);
				break;
			default:
				System.out.println(xCola);
				System.out.println("Opción no permitida ");
			}
		}while (opc!=5);
	}
}

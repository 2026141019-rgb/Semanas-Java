package Semana07_clase;
import java.util.Arrays;
import java.util.ArrayList;
public class ejercicio07x01 {

	public static void main(String [] args) {
		ArrayList < Integer > xB = new ArrayList<>();
		int[] xA = new int [10];
		xA[0] = 5;
		xA[1] = 8;
		xA[2] = -3;
		xA[8] = 14;
		System.out.println(Arrays.toString(xA));
		xB.add(9);
		xB.add(30);
		xB.add(-8);
		xB.add(2, -3);
		System.out.println(xB);
		//xB.removeLast();
		xB.remove(1);
		System.out.println(xB);

	}
}

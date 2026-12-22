package trabajo_En_Clase;
import java.util.ArrayList;
public class semana08_Pilas_ArrayList {

	public static void main(String [] args) {
		ArrayList<Integer> xPila=new ArrayList<>();
		xPila.add(1);
		xPila.add(2);
		xPila.add(3);
		xPila.add(4);
		System.out.println(xPila);
		xPila.removeLast();
		System.out.println(xPila);
		xPila.removeLast();
		System.out.println(xPila);
	}
}

package trabajo_En_Clase;
import java.util.ArrayDeque;
import java.util.Deque;

public class Semana08_Pilas_Deque {
	public static void main(String [] args){;
	Deque<Integer> xPila=new ArrayDeque<>();
	xPila.push(1);
	xPila.push(2);
	xPila.push(3);
	xPila.push(4);
	System.out.print(xPila);
	xPila.pop();
	System.out.print(xPila);
	xPila.pop();
	System.out.print(xPila);
	}
}

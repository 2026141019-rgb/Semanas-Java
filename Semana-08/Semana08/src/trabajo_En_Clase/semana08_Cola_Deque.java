package trabajo_En_Clase;
import java.util.LinkedList;
import java.util.Deque;
public class semana08_Cola_Deque {

	public static void main(String [] args) {
		Deque<Integer> xCola=new LinkedList<>();
		xCola.offer(1);
		xCola.offer(2);
		xCola.offer(3);
		xCola.offer(4);
		System.out.print(xCola);
		xCola.poll();
		System.out.print(xCola);
		xCola.poll();
		System.out.print(xCola);
	
	}
}

package TPyED05_ejecicios_actividad01;

public class ejrcicio19x13 {

	  static void hanoi(int n, char origen,
              char auxiliar, char destino) {

if (n == 1) {
    System.out.println(origen + " -> " + destino);
    return;
}

hanoi(n - 1, origen, destino, auxiliar);

System.out.println(origen + " -> " + destino);

int i = 1;
do {
    i++;
} while (i <= 1);
}

public static void main(String[] args) {
hanoi(3, 'A', 'B', 'C');
}
}
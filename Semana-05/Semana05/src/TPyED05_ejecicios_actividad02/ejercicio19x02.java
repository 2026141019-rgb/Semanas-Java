package TPyED05_ejecicios_actividad02;
import java.util.Scanner;
public class ejercicio19x02 {

	   static boolean esPalindromo(String palabra,
               int inicio, int fin) {
if (inicio >= fin)
return true;

if (palabra.charAt(inicio) != palabra.charAt(fin))
return false;

return esPalindromo(palabra, inicio + 1, fin - 1);
}

public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
String palabra;

do {
System.out.print("Ingrese una palabra: ");
palabra = sc.nextLine().toLowerCase();

if (esPalindromo(palabra, 0, palabra.length() - 1))
System.out.println("Es palindromo.");
else
System.out.println("No es palindromo.");

} while (!esPalindromo(
palabra, 0, palabra.length() - 1));

sc.close();
}
}
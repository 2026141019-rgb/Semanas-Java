package Actividad_Casa;
import java.io.*;
import java.util.Scanner;
public class Activi12x02_Agenda {


    public static void main(String[] args) throws IOException {

        Scanner sc = new Scanner(System.in);
        int op;

        do {
            System.out.println("\n1. Registrar contacto");
            System.out.println("2. Mostrar contactos");
            System.out.println("3. Salir");
            System.out.print("Opcion: ");
            op = sc.nextInt();
            sc.nextLine();

            if (op == 1) {
                FileWriter f = new FileWriter("agenda.txt", true);

                System.out.print("Nombre: ");
                String nombre = sc.nextLine();

                System.out.print("Telefono: ");
                String telefono = sc.nextLine();

                System.out.print("Correo: ");
                String correo = sc.nextLine();

                f.write(nombre + " | " + telefono + " | " + correo + "\n");
                f.close();

                System.out.println("Contacto guardado.");
            }

            if (op == 2) {
                BufferedReader f = new BufferedReader(
                    new FileReader("agenda.txt"));

                String linea;
                while ((linea = f.readLine()) != null) {
                    System.out.println(linea);
                }
                f.close();
            }

        } while (op != 3);

        sc.close();
    }
}

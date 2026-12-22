package Actividad_Casa;
import java.io.*;
import java.util.*;
public class Activi12x03 {

	  static Scanner sc = new Scanner(System.in);
	    static String archivo = "rolicito.rcl";

	    public static void main(String[] args) {
	        int op;

	        do {
	            System.out.println("\n--- AGENDA ---");
	            System.out.println("1. Registrar");
	            System.out.println("2. Buscar");
	            System.out.println("3. Modificar");
	            System.out.println("4. Borrar");
	            System.out.println("5. Mostrar");
	            System.out.println("6. Salir");
	            System.out.print("Opcion: ");
	            op = sc.nextInt();
	            sc.nextLine();

	            switch (op) {
	                case 1: registrar(); break;
	                case 2: buscar(); break;
	                case 3: actualizar(false); break;
	                case 4: actualizar(true); break;
	                case 5: mostrar(); break;
	                case 6: System.out.println("Hasta luego."); break;
	                default: System.out.println("Opcion incorrecta.");
	            }
	        } while (op != 6);
	    }

	    static void registrar() {
	        try (PrintWriter pw = new PrintWriter(
	                new FileWriter(archivo, true))) {
	            System.out.print("Nombre: ");
	            String n = sc.nextLine();
	            System.out.print("Telefono: ");
	            String t = sc.nextLine();
	            pw.println(n + " | " + t);
	            System.out.println("Contacto guardado.");
	        } catch (IOException e) {
	            System.out.println("Error al guardar.");
	        }
	    }

	    static void buscar() {
	        System.out.print("Nombre: ");
	        String n = sc.nextLine();
	        boolean ok = false;

	        try (Scanner f = new Scanner(new File(archivo))) {
	            while (f.hasNextLine()) {
	                String l = f.nextLine();
	                if (l.split(" \\| ")[0].equalsIgnoreCase(n)) {
	                    System.out.println(l);
	                    ok = true;
	                }
	            }
	            if (!ok) System.out.println("No encontrado.");
	        } catch (IOException e) {
	            System.out.println("Agenda vacia.");
	        }
	    }

	    static void actualizar(boolean borrar) {
	        System.out.print("Nombre: ");
	        String n = sc.nextLine();
	        ArrayList<String> lista = new ArrayList<>();
	        boolean ok = false;

	        try (Scanner f = new Scanner(new File(archivo))) {
	            while (f.hasNextLine()) {
	                String l = f.nextLine();
	                String[] d = l.split(" \\| ", 2);

	                if (d[0].equalsIgnoreCase(n)) {
	                    ok = true;
	                    if (!borrar) {
	                        System.out.print("Nuevo nombre: ");
	                        String nn = sc.nextLine();
	                        System.out.print("Nuevo telefono: ");
	                        lista.add(nn + " | " + sc.nextLine());
	                    }
	                } else lista.add(l);
	            }

	            if (ok) {
	                try (PrintWriter pw = new PrintWriter(
	                        new FileWriter(archivo))) {
	                    for (String l : lista) pw.println(l);
	                }
	                System.out.println(borrar ? "Contacto borrado." :
	                        "Contacto modificado.");
	            } else System.out.println("No encontrado.");

	        } catch (IOException e) {
	            System.out.println("Error con el archivo.");
	        }
	    }

	    static void mostrar() {
	        try (Scanner f = new Scanner(new File(archivo))) {
	            while (f.hasNextLine())
	                System.out.println(f.nextLine());
	        } catch (IOException e) {
	            System.out.println("Agenda vacia.");
	        }
	    }
	}

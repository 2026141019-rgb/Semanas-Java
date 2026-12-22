package Actividad03;
import java.util.Scanner;
public class ejercicios_activ_03x10 {
	
	public static void main(String[] args) {
		
		Scanner teclado = new Scanner(System.in);
		
		 double examenMat;
	        double tareaMat1, tareaMat2, tareaMat3;
	        double promedioTareasMat, notaMat;

	        double examenAlg;
	        double tareaAlg1, tareaAlg2;
	        double promedioTareasAlg, notaAlg;

	        double examenLeng;
	        double tareaLeng1, tareaLeng2, tareaLeng3;
	        double promedioTareasLeng, notaLeng;

	        double promedioGeneral;
	        
	        // MATEMATICAS
	        System.out.print("Ingrese la nota del examen de Matematicas: ");
	        examenMat = teclado.nextDouble();

	        System.out.print("Ingrese la nota de la tarea 1 de Matematicas: ");
	        tareaMat1 = teclado.nextDouble();

	        System.out.print("Ingrese la nota de la tarea 2 de Matematicas: ");
	        tareaMat2 = teclado.nextDouble();

	        System.out.print("Ingrese la nota de la tarea 3 de Matematicas: ");
	        tareaMat3 = teclado.nextDouble();

	        promedioTareasMat = (tareaMat1 + tareaMat2 + tareaMat3) / 3;

	        notaMat = (examenMat * 0.90) +
	                  (promedioTareasMat * 0.10);


	        // ALGORITMOS
	        System.out.print("Ingrese la nota del examen de Algoritmos: ");
	        examenAlg = teclado.nextDouble();

	        System.out.print("Ingrese la nota de la tarea 1 de Algoritmos: ");
	        tareaAlg1 = teclado.nextDouble();

	        System.out.print("Ingrese la nota de la tarea 2 de Algoritmos: ");
	        tareaAlg2 = teclado.nextDouble();

	        promedioTareasAlg = (tareaAlg1 + tareaAlg2) / 2;

	        notaAlg = (examenAlg * 0.80) +
	                  (promedioTareasAlg * 0.20);


	        // LENGUAJE DE PROGRAMACION
	        System.out.print("Ingrese la nota del examen de Lenguaje: ");
	        examenLeng = teclado.nextDouble();

	        System.out.print("Ingrese la nota de la tarea 1 de Lenguaje: ");
	        tareaLeng1 = teclado.nextDouble();

	        System.out.print("Ingrese la nota de la tarea 2 de Lenguaje: ");
	        tareaLeng2 = teclado.nextDouble();

	        System.out.print("Ingrese la nota de la tarea 3 de Lenguaje: ");
	        tareaLeng3 = teclado.nextDouble();

	        promedioTareasLeng =
	                (tareaLeng1 + tareaLeng2 + tareaLeng3) / 3;

	        notaLeng = (examenLeng * 0.85) +
	                   (promedioTareasLeng * 0.15);


	        // PROMEDIO GENERAL
	        promedioGeneral = (notaMat + notaAlg + notaLeng) / 3;


	        System.out.println("\n--- RESULTADOS ---");

	        System.out.println("Nota final de Matematicas: " + notaMat);
	        System.out.println("Nota final de Algoritmos: " + notaAlg);
	        System.out.println("Nota final de Lenguaje de Programacion: " + notaLeng);
	        System.out.println("Promedio general: " + promedioGeneral);
	}
}

package actividad_3;

import java.util.Random;

public class P8_Ejercicio_realizar_un_programa {

    public static void main(String[] args) {
    	
    	Random aleatorio = new Random();
    	
    	 char letra = (char) ('A' + aleatorio.nextInt(26));
    	 
    	 System.out.println("Letra generada: " + letra);
    	 
    	 if (letra == 'A' || letra == 'E' || letra == 'I' || letra == 'O' || letra == 'U') {
    		 System.out.println("La letra es una vocal.");
    	 } else {
    		 System.out.println("La letra es una consonante.");
    		 
    	 }
    }
}

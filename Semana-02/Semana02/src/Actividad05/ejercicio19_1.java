package Actividad05;

public class ejercicio19_1 {

	public static double loge() {
		  return loge(1.0, 1.0, 1.0, 1);
	}
	
	static public double loge(double enl, double delta, double fact, int n) {
		
		if (enl == enl + delta) {
			return enl;
		}
		
		   enl += delta;
	        n++;
	        fact *= n;
	        delta = 1.0 / fact;
	        
	        return loge(enl, delta, fact, n);
	}
	
	 public static void main(String[] args) {

	        double resultado = loge();

	        System.out.println("Valor aproximado de e: " + resultado);

			
		}
		
	}

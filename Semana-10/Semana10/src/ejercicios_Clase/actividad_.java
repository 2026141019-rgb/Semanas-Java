package ejercicios_Clase;

public class actividad_ {
	
	   public static void busquedaLineal(int[] xVector, int origen) {

	        String indices = "";

	        for(int i = 0; i < xVector.length; i++) {
	            if(xVector[i] == origen) {
	                if(!indices.isEmpty())
	                    indices += ", ";

	                indices += i;
	            }
	        }

	        System.out.println("Indices encontrados: [" + indices + "]");
	    }

	    public static void main(String[] args) {

	        int[] xA = {8,-5,8,3,8,7,4,8,1,8,9,8};

	        int x = 8;

	        busquedaLineal(xA, x);
	    }
	}

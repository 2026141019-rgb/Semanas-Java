package ejercicios_Clase;

public class Ejercicio_clase10x01 {

	public static int busquedaLineal(int[] xVector,int origen) {
		for(int i=0;i<xVector.length;i++) {
			if(xVector[i]==origen)
				return i;
		}
		return -1;
	}
	public static void main(String[] args) {
		int[] xA = {8,-5,3,7,4,1,9};
		int x;
		x=busquedaLineal(xA,1);
		if(x!=-1)
			System.out.println("Encontrado en xA["+x+"]");
		else
			System.out.println("NO Encontrado");
	}
}

package actividad_2_r3;

public class r9_ver_cómo_se_trabaja_a_nivel_de_bit {
	
	public static void main(String[] args) {
		
		byte operando1;
		byte operando2;
		byte resultado;
		
		// PONER UN BIT A 0
		operando1 = 43;
		operando2 = 119;
		
		//&
		resultado = (byte) (operando1 & operando2);
		System.out.println("resultado:" + resultado);
		
		//PONER UN BIT A 1
		operando1 = 43;
		operando2 = 16;
		
		resultado = (byte) (operando1 | operando2);
		
		System.out.println("PONER UN BIT A 1");
		System.out.println("resultado: " + resultado);
		
		// DESPLAZAMIENTO DE BITS HACIA LA DERECHA
		operando1 = 45;
		
		resultado = (byte) (operando1 >> 2);
		
		System.out.println("DESPLAZAMIENTO DE BITS HACIA LA DERECHA");
        System.out.println("resultado: " + resultado);
        
        // VISUALIZAR LOS BITS DE UN BYTE
        byte datoVisualizarBits = 45;
        
        System.out.print("Bits de 45: ");
        
        for (byte i = 64; i > 0; i = (byte) (i / 2)) {
        	
        	resultado = (byte) (datoVisualizarBits & i);
        	
        	if (resultado > 0) {
        		System.out.print("1");
        	} else {
        		System.out.print("0");
        		
        	}
        	
        }
        
	}

}

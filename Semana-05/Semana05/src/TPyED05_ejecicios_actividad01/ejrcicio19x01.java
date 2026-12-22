package TPyED05_ejecicios_actividad01;

public class ejrcicio19x01 {

    static double loge(double suma, double delta,
            double fact, int n) {

suma += delta;
n++;
fact *= n;
delta = 1.0 / fact;

if (suma == suma + delta)
 return suma;

return loge(suma, delta, fact, n);
}

public static void main(String[] args) {
System.out.println("Valor de e: "
     + loge(1.0, 1.0, 1.0, 1));
}
}

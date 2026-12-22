package Actividad_Casa;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Random;
public class Actividad_COLAS_02x06 {

	static class Cliente {
        double llegada;

        Cliente(double llegada) {
            this.llegada = llegada;
        }
    }

    static class Caja {
        double minimo;
        double maximo;
        double fin;
        boolean ocupada;
        boolean abierta;

        Caja(double minimo, double maximo) {
            this.minimo = minimo;
            this.maximo = maximo;
            this.fin = 0;
            this.ocupada = false;
            this.abierta = true;
        }
    }

    static Queue<Cliente> fila = new LinkedList<>();
    static Caja[] cajas = new Caja[4];
    static Random aleatorio = new Random();

    static int atendidos = 0;
    static int filaMaxima = 0;

    static double esperaMaxima = 0;
    static double sumaFila = 0;
    static double tiempoCaja4 = 0;

    // Asignar clientes a las cajas disponibles
    public static void atenderClientes(double tiempo) {

        while (!fila.isEmpty()) {

            int[] disponibles = new int[4];
            int cantidad = 0;

            for (int i = 0; i < 4; i++) {

                if (cajas[i].abierta && !cajas[i].ocupada) {
                    disponibles[cantidad] = i;
                    cantidad++;
                }
            }

            if (cantidad == 0) {
                break;
            }

            // Elegir una caja disponible al azar
            int posicion = aleatorio.nextInt(cantidad);
            int numeroCaja = disponibles[posicion];

            Cliente cliente = fila.poll();

            double espera = tiempo - cliente.llegada;

            if (espera > esperaMaxima) {
                esperaMaxima = espera;
            }

            // Calcular tiempo de atencion
            Caja caja = cajas[numeroCaja];

            double servicio = caja.minimo
                    + aleatorio.nextDouble()
                    * (caja.maximo - caja.minimo);

            caja.fin = tiempo + servicio;
            caja.ocupada = true;
        }

        // Cerrar la cuarta caja cuando la fila queda vacia
        if (fila.isEmpty()) {
            cajas[3].abierta = false;
        }
    }

    public static void main(String[] args) {

        // Crear las cuatro cajas
        cajas[0] = new Caja(1.5, 2.5);
        cajas[1] = new Caja(2.0, 5.0);
        cajas[2] = new Caja(2.0, 4.0);
        cajas[3] = new Caja(2.0, 4.5);

        double tiempo = 0;
        double siguienteLlegada = aleatorio.nextDouble() * 2;

        // Simular 7 horas: 420 minutos
        while (tiempo < 420) {

            double proximoEvento = siguienteLlegada;

            // Buscar la proxima caja que termina
            for (int i = 0; i < 4; i++) {

                if (cajas[i].ocupada
                        && cajas[i].fin < proximoEvento) {

                    proximoEvento = cajas[i].fin;
                }
            }

            if (proximoEvento > 420) {
                break;
            }

            // Actualizar estadisticas de la fila
            double diferencia = proximoEvento - tiempo;

            sumaFila += fila.size() * diferencia;

            if (cajas[3].abierta) {
                tiempoCaja4 += diferencia;
            }

            tiempo = proximoEvento;

            // Finalizar las atenciones terminadas
            for (int i = 0; i < 4; i++) {

                if (cajas[i].ocupada
                        && cajas[i].fin <= tiempo) {

                    cajas[i].ocupada = false;
                    atendidos++;
                }
            }

            // Abrir la cuarta caja si hay mas de 20 esperando
            if (fila.size() > 20) {
                cajas[3].abierta = true;
            }

            // Atender a los clientes que esperan
            atenderClientes(tiempo);

            // Registrar una nueva llegada
            if (siguienteLlegada <= tiempo) {

                fila.offer(new Cliente(tiempo));

                if (fila.size() > filaMaxima) {
                    filaMaxima = fila.size();
                }

                if (fila.size() > 20) {
                    cajas[3].abierta = true;
                }

                atenderClientes(tiempo);

                // Nueva llegada: intervalo uniforme entre 0 y 2
                siguienteLlegada = tiempo
                        + aleatorio.nextDouble() * 2;
            }
        }

        // Completar el calculo hasta los 420 minutos
        sumaFila += fila.size() * (420 - tiempo);

        if (cajas[3].abierta) {
            tiempoCaja4 += 420 - tiempo;
        }

        // Mostrar estadisticas
        System.out.println("\nESTADISTICAS DEL SUPERMERCADO");
        System.out.println("--------------------------------");
        System.out.println("Tiempo de simulacion: 7 horas");
        System.out.println("Clientes atendidos: " + atendidos);

        System.out.printf("Tamano medio de la fila: %.2f%n",
                sumaFila / 420);

        System.out.println("Tamano maximo de la fila: "
                + filaMaxima);

        System.out.printf("Tiempo maximo de espera: %.2f minutos%n",
                esperaMaxima);

        System.out.printf("Tiempo de apertura de la caja 4: %.2f minutos%n",
                tiempoCaja4);
    }
}

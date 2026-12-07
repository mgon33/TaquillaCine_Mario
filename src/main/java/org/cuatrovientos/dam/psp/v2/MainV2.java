package org.cuatrovientos.dam.psp.v2;

public class MainV2 {
    public static void main() throws InterruptedException{
        Cine cine = new Cine();
        ZonaColas zonaColas = new ZonaColas();

        GeneradorClientes generador = new GeneradorClientes(zonaColas);
        Thread hiloGenerador = new Thread(generador);

        Taquilla[] taquillas = new Taquilla[Configuracion.NUM_TAQUILLAS];
        Thread[] hilosTaquillas = new Thread[Configuracion.NUM_TAQUILLAS];

        for (int i = 0; i < Configuracion.NUM_TAQUILLAS; i++) {
            taquillas[i] = new Taquilla(i + 1, zonaColas, cine);
            hilosTaquillas[i] = new Thread(taquillas[i]);
        }

        System.out.println("---SE ABREN LAS TAQUILLAS---");

        long inicio = System.currentTimeMillis();

        hiloGenerador.start();
        for (Thread hilo: hilosTaquillas){
            hilo.start();
        }

        Configuracion.dormirSegundosSimulados(Configuracion.MINUTOS_APERTURA * 60);

        hiloGenerador.join();

        System.out.println("---EMPIEZA LA PELÍCULA: SE CIERRAN LAS TAQUILLAS---");
        for (Thread hilo: hilosTaquillas){
            hilo.interrupt();
        }
        for (Thread hilo: hilosTaquillas){
            hilo.join();
        }

        int clientesTotales = generador.getContadorClientes();
        int vendidas = 0;

        System.out.println("---RESULTADOS---");
        for (int i = 0; i < taquillas.length; i++) {
            System.out.println("Taquilla " + (i + 1) + " vendió: " + taquillas[i].getEntradasVendidas());
            vendidas += taquillas[i].getEntradasVendidas();
        }

        int sinEntrada = clientesTotales - vendidas;

        System.out.println("Clientes que llegaron: " + clientesTotales);
        System.out.println("Vieron la película:    " + vendidas);
        System.out.println("Sin entrada:           " + sinEntrada);
        System.out.println("Asientos libres:       " + cine.getAsientosLibres());
        System.out.println("  - Se fueron (colas llenas): " + zonaColas.getClientesRechazados());
        System.out.println("  - Se quedaron en cola:      " + zonaColas.totalPersonas());

        long segundosSimulados = (cine.getMsUltimaVenta() - inicio) / Configuracion.MS_POR_SEGUNDO_SIMULADO;
        long minutos = segundosSimulados / 60;
        long segundos = segundosSimulados % 60;

        if (cine.getAsientosLibres() == 0){
            System.out.println("¡Entradas agotadas en " + minutos + " min " + segundos + " s!");
        } else {
            System.out.println("No se agotaron. Última venta a los " + minutos + " min " + segundos + " s");
        }
    }
}

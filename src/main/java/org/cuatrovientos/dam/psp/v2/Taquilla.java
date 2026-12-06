package org.cuatrovientos.dam.psp.v2;

import java.util.Random;

public class Taquilla implements Runnable{
    private final int id;
    private final Cola cola;
    private final Cine cine;
    private final Random random = new Random();
    private int entradasVendidas = 0;

    public Taquilla(int id, Cola cola, Cine cine){
        this.id = id;
        this.cola = cola;
        this.cine = cine;
    }

    public int getEntradasVendidas() {
        return entradasVendidas;
    }

    @Override
    public void run() {
        try {
            while(!Thread.currentThread().isInterrupted()){
                Cliente cliente = cola.atender();

                int segundosVenta = random.nextInt(Configuracion.SEG_VENTA_MIN, Configuracion.SEG_VENTA_MAX + 1);
                Configuracion.dormirSegundosSimulados(segundosVenta);

                if (cine.venderEntrada()){
                    entradasVendidas++;
                    System.out.println("Taquilla " + id + " vende entrada al cliente " + cliente.getId());
                } else {
                    System.out.println("Taquilla " + id + ": cliente " + cliente.getId() + " se queda sin entrada");
                }
            }
        } catch (InterruptedException e){
            System.out.println("Taquilla " + id + " cerrada");
        }
    }
}

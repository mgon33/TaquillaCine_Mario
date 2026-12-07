package org.cuatrovientos.dam.psp.v2;

import java.util.Random;

public class GeneradorClientes implements Runnable{
    private final ZonaColas zonaColas;
    private int contadorClientes = 0;
    private final Random random = new Random();

    public GeneradorClientes(ZonaColas zonaColas){
        this.zonaColas = zonaColas;
    }

    @Override
    public void run() {
        try {
            for (int minuto = 0; minuto < Configuracion.MINUTOS_APERTURA; minuto ++){
                int n =  random.nextInt(Configuracion.CLIENTES_MIN_POR_MINUTO, Configuracion.CLIENTES_MAX_POR_MINUTO + 1);

                System.out.println("Minuto " + minuto + ": llegan " + n + " clientes");

                for (int i = 0; i < n; i++){
                    Configuracion.dormirSegundosSimulados(60 / n);

                    contadorClientes++;

                    int numCola = zonaColas.entrar(new Cliente(contadorClientes));

                    if (numCola == -1) {
                        System.out.println("Cliente " + contadorClientes + " se va: todas las colas llenas");
                    } else {
                        System.out.println("Cliente " + contadorClientes + " entra en la cola " + numCola);
                    }
                    zonaColas.mostrarEstado();
                }
            }
        } catch (InterruptedException e){
            System.out.println("Generador de clientes interrumpido");
        }
    }

    public int getContadorClientes() {
        return contadorClientes;
    }
}

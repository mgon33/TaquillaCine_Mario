package org.cuatrovientos.dam.psp.v1;

import java.util.Random;

public class GeneradorClientes implements Runnable{
    private final Cola cola;
    private int contadorClientes = 0;
    private final Random random = new Random();

    public GeneradorClientes(Cola cola){
        this.cola = cola;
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

                    cola.entrar(new Cliente(contadorClientes));

                    System.out.println("Llega el cliente " + contadorClientes + ". En cola: " + cola.tamano());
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

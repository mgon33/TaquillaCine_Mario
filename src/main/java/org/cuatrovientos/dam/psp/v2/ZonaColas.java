package org.cuatrovientos.dam.psp.v2;

import java.util.ArrayList;
import java.util.Random;

public class ZonaColas {
    private final Cola[] colas = new Cola[Configuracion.NUM_COLAS];
    private final Random random = new Random();
    private int clientesRechazados = 0;

    public ZonaColas(){
        for (int i = 0; i < colas.length; i++) {
            colas[i] = new Cola();
        }
    }

    public synchronized int entrar(Cliente c){
        ArrayList<Integer> colasLibres = new ArrayList<>();
        for (int i = 0; i < colas.length; i++) {
            if (!colas[i].estaLlena()){
                colasLibres.add(i);
            }
        }

        if (colasLibres.isEmpty()){
            clientesRechazados++;
            return -1;
        }

        int elegida = colasLibres.get(random.nextInt(colasLibres.size()));
        colas[elegida].entrar(c);
        notifyAll();
        return elegida + 1;
    }

    public synchronized Cliente atender() throws InterruptedException{
        while (totalPersonas() == 0){
            wait();
        }

        int masLarga = 0;
        for (int i = 0; i < colas.length; i++) {
            if (colas[i].tamano() > colas[masLarga].tamano()){
                masLarga = i;
            }
        }
        return colas[masLarga].sacar();
    }

    public synchronized int totalPersonas(){
        int total = 0;
        for (Cola cola: colas){
            total += cola.tamano();
        }
        return total;
    }

    public synchronized void mostrarEstado(){
        System.out.print(" Colas: ");
        for (int i = 0; i < colas.length; i++) {
            System.out.print(colas[i].tamano() + " ");
        }
        System.out.println();
    }

    public synchronized int getClientesRechazados() {
        return clientesRechazados;
    }
}

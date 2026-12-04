package org.cuatrovientos.dam.psp.v1;

import java.util.LinkedList;

public class Cola {
    private final LinkedList<Cliente> listaClientes = new LinkedList<>();

    public synchronized void entrar(Cliente c){
        listaClientes.add(c);
        notifyAll();
    }

    public synchronized Cliente atender() throws InterruptedException {
        while(listaClientes.isEmpty()){
            wait();
        }
        return listaClientes.pollFirst();
    }

    public synchronized int tamano(){
        return listaClientes.size();
    }
}

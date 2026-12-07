package org.cuatrovientos.dam.psp.v2;

import java.util.LinkedList;

public class Cola {
    private final LinkedList<Cliente> listaClientes = new LinkedList<>();

    public void entrar(Cliente c){
        listaClientes.add(c);
    }

    public Cliente sacar(){
        return listaClientes.pollFirst();
    }

    public int tamano(){
        return listaClientes.size();
    }

    public boolean estaLlena(){
        return listaClientes.size() >= Configuracion.MAX_PERSONAS_COLA;
    }
}

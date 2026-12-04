package org.cuatrovientos.dam.psp.v1;

public class Cine {
    private int asientosLibres = Configuracion.NUM_ASIENTOS;

    public synchronized boolean venderEntrada(){
        if (asientosLibres > 0){
            asientosLibres = asientosLibres - 1;
            return true;
        } else return false;
    }

    public synchronized int getAsientosLibres(){
        return asientosLibres;
    }
}

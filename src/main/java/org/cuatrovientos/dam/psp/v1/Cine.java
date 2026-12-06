package org.cuatrovientos.dam.psp.v1;

public class Cine {
    private int asientosLibres = Configuracion.NUM_ASIENTOS;
    private long msUltimaVenta = 0;

    public synchronized boolean venderEntrada(){
        if (asientosLibres > 0){
            asientosLibres = asientosLibres - 1;

            msUltimaVenta = System.currentTimeMillis();

            return true;
        } else return false;
    }

    public synchronized int getAsientosLibres(){
        return asientosLibres;
    }

    public synchronized long getMsUltimaVenta(){
        return msUltimaVenta;
    }
}

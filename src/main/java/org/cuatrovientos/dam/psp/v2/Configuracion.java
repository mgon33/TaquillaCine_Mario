package org.cuatrovientos.dam.psp.v2;

public class Configuracion {

    public static final int NUM_TAQUILLAS = 2;
    public static final int NUM_ASIENTOS = 200;
    public static final int MINUTOS_APERTURA = 30;

    public static final int SEG_VENTA_MIN = 20;
    public static final int SEG_VENTA_MAX = 30;

    public static final int CLIENTES_MIN_POR_MINUTO = 10;
    public static final int CLIENTES_MAX_POR_MINUTO = 15;

    public static final int NUM_COLAS = 4;
    public static final int MAX_PERSONAS_COLA = 10;

    public static final int MS_POR_SEGUNDO_SIMULADO = 10;

    public static void dormirSegundosSimulados(int segundos) throws InterruptedException{
        int msDormir = segundos * MS_POR_SEGUNDO_SIMULADO;

        Thread.sleep(msDormir);
    }
}

package org.cuatrovientos.dam.psp.v1;

public class MainV1 {
    static void main() throws InterruptedException{
        System.out.println("Durmiendo 100 segundos simulados");
        Configuracion.dormirSegundosSimulados(100);
        System.out.println("Listo!");
    }
}

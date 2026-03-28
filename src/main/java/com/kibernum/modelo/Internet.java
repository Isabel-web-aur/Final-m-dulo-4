package com.kibernum.modelo;

public class Internet extends Servicios {
    private int velocidad;

    public Internet(String nombre, double costoMensual, int velocidad) {
        super(nombre, costoMensual);
        this.velocidad = velocidad;
    }

    @Override
    public double calcularCosto() {

        if (this.velocidad > 500) {
            return getCostoMensual() + 5000;
        }
        return getCostoMensual();
    }
}

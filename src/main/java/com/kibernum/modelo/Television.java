package com.kibernum.modelo;

public class Television extends Servicios {
    private int canales;

    public Television(String nombre, double costoMensual, int canales) {
        super(nombre, costoMensual);
        this.canales = canales;
    }

    @Override
    public double calcularCosto() {
        return getCostoMensual();
    }
}
package com.kibernum.modelo;

public class Telefonia extends Servicios {
    private int minutos;

    public Telefonia(String nombre, double costoMensual, int minutos) {
        super(nombre, costoMensual);
        this.minutos = minutos;
    }

    @Override
    public double calcularCosto() {
        return getCostoMensual(); // Costo fijo por ahora
    }
}
package com.kibernum.modelo;

public abstract class Servicios {
    private String nombre;
    private double costoMensual;

    public Servicios (String nombre,double costoMensual)
    {
        this.nombre= nombre;
        this.costoMensual= costoMensual;

    }
    public abstract double calcularCosto();
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getCostoMensual() {
        return costoMensual;
    }

    public void setCostoMensual(double costoMensualostoMensual) {
        this.costoMensual = costoMensual;
    }
}

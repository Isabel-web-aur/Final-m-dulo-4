package com.kibernum.modelo;

import java.util.ArrayList;
import java.util.StringJoiner;

public class Cliente {
    private String nombre;
    private String rut;
    private ArrayList<Servicios> misServicios;

    public Cliente(String nombre, String rut) {
        this.nombre = nombre;
        this.rut= rut;
        this.misServicios = new ArrayList<>();
    }
  public String getNombre(){
        return nombre;}
    public void setNombre(String nombre) {
        this.nombre=nombre;
    }

    public String getRut() {
        return rut;}
    public void setRut(String rut){
        this.rut= rut;}

public void añadirServicio(Servicios s){

}
public double calcularTotalPagar(){
        double total=0;
         for  (Servicios s :misServicios){
             total=total+ s.calcularCosto();}
         return total;
}


}



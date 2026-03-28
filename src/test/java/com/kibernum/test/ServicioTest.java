package com.kibernum.test;
import com.kibernum.modelo.*;
import com.kibernum.modelo.Internet;
import com.kibernum.modelo.Telefonia;
import com.kibernum.modelo.Television;


public class ServicioTest {
    public static void main(String[] args){
        System.out.println("---Iniciando Pruebas Unitarias---");
        Internet i2=new Internet("Fibra Alta",30000,600);
        double resultado2= i2.calcularCosto();
        Internet i1 = new Internet("Fibra Alta", 30000, 600);
        double resultado1 = i1.calcularCosto();
        System.out.println("Prueba Internet 600 Mbps: " + (resultado1 == 35000 ? "PASADO " : "FALLÓ  (Dio: " + resultado1 + ")"));


        Television tv = new Television("Plan TV", 15000, 80);
        double resultadoTv = tv.calcularCosto();
        System.out.println("Prueba Televisión: " + (resultadoTv == 15000 ? "PASADO " : "FALLÓ  (Dio: " + resultadoTv + ")"));


        Telefonia tel = new Telefonia("Plan Habla Más", 10000, 200); // 200 minutos
        double resultadoTel = tel.calcularCosto();

        System.out.println("Prueba Telefonía: " + (resultadoTel == 10000 ? "PASADO " : "FALLÓ  (Dio: " + resultadoTel + ")"));



    }






}

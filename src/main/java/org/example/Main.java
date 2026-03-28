package org.example;
import com.kibernum.modelo.*;


//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args){
        Cliente cliente1=new Cliente("Isabel Pacheco","8.443.985-9");

Internet fibra =new Internet("Plan Fibra Pro",30000,600);
Television cable =new Television("Plan tv Full",15000,80);
        cliente1.añadirServicio(fibra);
        cliente1.añadirServicio(cable);

        System.out.println("----Resumen de cuenta----");
        System.out.println("Cliente:"+cliente1.getNombre());
        System.out.println("Rut: "+cliente1.getRut());
        System.out.println("Total a pagar este mes : $"+cliente1.calcularTotalPagar());
        System.out.println("-------------");

    }
}
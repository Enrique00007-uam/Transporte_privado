package org.example;
import java.util.Scanner;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Conductores conductor1 =  new Conductores("Pablo aleman", "3 vehiculo liviano", 5 );

        Clientes cliente1 = new Clientes("Joshua", "1739-1839", "joshuaV@gmail.com");
        Clientes cliente2 = new Clientes("Enrique","4567-8765", "enriqueS@gmail.com");
        Vehiculo camioneta = new  Vehiculo("J4351", "Susuki", 4, conductor1, Vehiculo.TipoDeVehiculo.CAMIONETA);

        Viaje tour = new Viaje("Managua","Leon",3200.52, camioneta, cliente1);

        System.out.println(tour);
    }
}
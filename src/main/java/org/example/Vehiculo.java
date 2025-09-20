package org.example;

import java.lang.classfile.instruction.ReturnInstruction;
import java.lang.classfile.instruction.SwitchCase;

public class Vehiculo {
    String placa;
    String modelo;
    Integer capacidadPasajeros;
    Conductores conductor;
    TipoDeVehiculo Tvehiculo;


    public Vehiculo(String placa, String modelo, Integer capacidadPasajeros, Conductores conductor,  TipoDeVehiculo Tvehiculo) {
        this.placa = placa;
        this.modelo = modelo;
        this.capacidadPasajeros = capacidadPasajeros;
        this.conductor = conductor;
        this.Tvehiculo = Tvehiculo;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public Integer getCapacidadPasajeros() {
        return capacidadPasajeros;
    }

    public void setCapacidadPasajeros(Integer capacidadPasajeros) {
        this.capacidadPasajeros = capacidadPasajeros;
    }

    public Conductores getConductor() {
        return conductor;
    }

    public void setConductor(Conductores conductor) {
        this.conductor = conductor;
    }

    @Override
    public String toString() {
        return "El vehiculo tiene la placa " + placa + " \nEl modelo del vehiculo es: "
                + modelo + "\n La capacidad de pasajeros es: " + capacidadPasajeros +
                "\n\nEl conductor es " + conductor + "\nEl tipo de vehiculo es: " + Tvehiculo;

    }


    enum TipoDeVehiculo {

        CARRO, MOTO, CAMIONETA;

        public String getTvehiculo() {
            switch(this){
                case MOTO: return "Moto";
                case CAMIONETA: return "Camioneta";
                case CARRO: return "Carro";
                default: return "Vehiculo desconocido";

            }
        }
        }
}



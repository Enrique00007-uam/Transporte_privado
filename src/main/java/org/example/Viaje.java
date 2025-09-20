package org.example;
import org.example.Vehiculo;
import org.example.Clientes;

public class Viaje {
    String origen;
    String destino;
    Double costo;
    Vehiculo vehiculo;
    Clientes cliente;

    public Viaje(String origen, String destino, Double costo, Vehiculo vehiculo, Clientes cliente) {
        this.origen = origen;
        this.destino = destino;
        this.costo = costo;
        this.vehiculo = vehiculo;
        this.cliente = cliente;
    }

    public String getOrigen() {
        return origen;
    }

    public void setOrigen(String origen) {
        this.origen = origen;
    }

    public String getDestino() {
        return destino;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }

    public Double getCosto() {
        return costo;
    }

    public void setCosto(Double costo) {
        this.costo = costo;
    }

    public Vehiculo getVehiculo() {
        return vehiculo;
    }

    public void setVehiculo(Vehiculo vehiculo) {
        this.vehiculo = vehiculo;
    }

    public Clientes getCliente() {
        return cliente;
    }

    public void setCliente(Clientes cliente) {
        this.cliente = cliente;
    }

    @Override
    public String toString() {
        return
        "El viaje con Origen: " + origen + "\n" +
        "Con destino a: " + destino + "\n" + "Con un precio de: " + costo +
        "C$" + "\n\n" + vehiculo;
    }
}

package org.example;
import org.example.Usuario;

public class Clientes extends Usuario {
    String telefono;
    String email;


    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Clientes(String nombre, String telefono, String email) {
        this.nombre = nombre;
        this.telefono = telefono;
        this.email = email;
    }

    @Override
    public String toString() {
        return "El nombre del cliente es: " + nombre +", el numero del telefono es: " + telefono + ", el email es: " + email;

    }
}

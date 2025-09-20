package org.example;
import org.example.Usuario;

public class Conductores extends Usuario {

    String licencia;
    Integer aniosExperiencia;

    public Conductores(String nombre, String licencia, Integer aniosExperiencia) {
        this.nombre = nombre;
        this.licencia = licencia;
        this.aniosExperiencia = aniosExperiencia;
    }

    public String getLicencia() {
        return licencia;
    }

    public void setLicencia(String licencia) {
        this.licencia = licencia;
    }

    public Integer getAniosExperiencia() {
        return aniosExperiencia;
    }

    public void setAniosExperiencia(Integer aniosExperiencia) {
        this.aniosExperiencia = aniosExperiencia;
    }

    @Override
    public String toString() {
        return nombre + "\nLa licencia es: " + licencia + "\nLos años de experiencia es: " + aniosExperiencia;
    }
}

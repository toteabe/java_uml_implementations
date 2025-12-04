package org.iesvdm.gestor_pistas;

import java.util.Arrays;

public class Polideportivo {
    
    private String nombre;
    private String direccion;
    private double extension;
    private Pista[] pistas;

    public Polideportivo() {
    }

    public Polideportivo(String nombre, String direccion, double extension, Pista[] pistas) {
        this.nombre = nombre;
        this.direccion = direccion;
        this.extension = extension;
        this.pistas = pistas;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public double getExtension() {
        return extension;
    }

    public void setExtension(double extension) {
        this.extension = extension;
    }

    public Pista[] getPistas() {
        return pistas;
    }

    public void setPistas(Pista[] pistas) {
        this.pistas = pistas;
    }

    @Override
    public String toString() {
        return "Polideportivo [nombre=" + nombre + ", direccion=" + direccion + ", extension=" + extension + ", pistas="
                + Arrays.toString(pistas) + "]";
    }

    

    
}

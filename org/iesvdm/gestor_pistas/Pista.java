package org.iesvdm.gestor_pistas;

import java.time.LocalDateTime;

public class Pista {
    
    private byte codigo;
    private String tipo;
    private boolean operativa;
    private double precio;
    private LocalDateTime fechaUltimaReserva; 
    private Polideportivo polideportivo;
    
    public Pista() {
    }

    public Pista(byte codigo, String tipo, boolean operativa, double precio, LocalDateTime fechaUltimaReserva,
            Polideportivo polideportivo) {
        this.codigo = codigo;
        this.tipo = tipo;
        this.operativa = operativa;
        this.precio = precio;
        this.fechaUltimaReserva = fechaUltimaReserva;
        this.polideportivo = polideportivo;
    }

    public byte getCodigo() {
        return codigo;
    }

    public void setCodigo(byte codigo) {
        this.codigo = codigo;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public boolean isOperativa() {
        return operativa;
    }

    public void setOperativa(boolean operativa) {
        this.operativa = operativa;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public LocalDateTime getFechaUltimaReserva() {
        return fechaUltimaReserva;
    }

    public void setFechaUltimaReserva(LocalDateTime fechaUltimaReserva) {
        this.fechaUltimaReserva = fechaUltimaReserva;
    }

    public Polideportivo getPolideportivo() {
        return polideportivo;
    }

    public void setPolideportivo(Polideportivo polideportivo) {
        this.polideportivo = polideportivo;
    }

    @Override
    public String toString() {
        return "Pista [codigo=" + codigo + ", tipo=" + tipo + ", operativa=" + operativa + ", precio=" + precio
                + ", fechaUltimaReserva=" + fechaUltimaReserva + ", polideportivo=" + polideportivo + "]";
    } 

}

package org.iesvdm.gestor_pistas;

public class Main {
 
    public static void main(String[] args) {
        
        Polideportivo lasLagunas = new Polideportivo();

        lasLagunas.setNombre("Las Lagunas");
        lasLagunas.setDireccion("Camino del Albero, 14");
        lasLagunas.setExtension(-1.0);

        Pista[] pistasLasLagunas = new Pista[6];
        pistasLasLagunas[0] = new Pista((byte)1, "Fútbol Sala", true, 50, null, lasLagunas);

        lasLagunas.setPistas(null);



    }
    
}

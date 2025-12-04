package org.iesvdm;

class Prueba {

    public static int contadorEstatico = 3;
    private int contadorInterno;

    public static void main(String[] args) {
        
        IO.println(Prueba.contadorEstatico);


        Prueba prueba = new Prueba();
        prueba.contadorInterno = 4;

        Prueba.contadorEstatico = 7;

        prueba.cambiar();

        Prueba prueba2 = new Prueba();
        prueba2.contadorInterno = 6;

        IO.println(prueba);

        IO.println(prueba2);

    }

    public int cambiar() {

        contadorEstatico++;
        
        return contadorEstatico;
    
    }


    @Override
    public String toString() {
        return "Prueba [contadorInterno=" + contadorInterno 
        + " contadorEstatico ="+contadorEstatico+"]";
    }
        

}

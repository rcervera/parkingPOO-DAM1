package org.dam1.parking;

public class PlacaGran extends PlacaAparcament {

    public PlacaGran(int numero, Coordenada[] coordenades) {
        super(numero, coordenades);
    }

    @Override
    public boolean potAparcar(Vehicle v) {
        return true;
    }
}
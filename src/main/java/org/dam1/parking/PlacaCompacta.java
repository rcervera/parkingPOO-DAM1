package org.dam1.parking;

public class PlacaCompacta extends PlacaAparcament {

    public PlacaCompacta(int numero, Coordenada[] coordenades) {
        super(numero, coordenades);
    }

    @Override
    public boolean potAparcar(Vehicle v) {
        return v.getMida() == MidaVehicle.PETIT;
    }
}
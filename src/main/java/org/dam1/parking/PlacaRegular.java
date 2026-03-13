package org.dam1.parking;

public class PlacaRegular extends PlacaAparcament {

    public PlacaRegular(int numero, Coordenada[] coordenades) {
        super(numero, coordenades);
    }

    @Override
    public boolean potAparcar(Vehicle v) {
        return v.getMida() == MidaVehicle.PETIT ||
               v.getMida() == MidaVehicle.MITJA;
    }
}
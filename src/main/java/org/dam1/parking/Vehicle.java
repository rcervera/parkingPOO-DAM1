package org.dam1.parking;

public abstract class Vehicle {

    protected String matricula;
    protected MidaVehicle mida;

    public Vehicle(String matricula, MidaVehicle mida) {
        this.matricula = matricula;
        this.mida = mida;
    }

    public String getMatricula() {
        return matricula;
    }

    public MidaVehicle getMida() {
        return mida;
    }
}
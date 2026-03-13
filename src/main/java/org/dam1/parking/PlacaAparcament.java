package org.dam1.parking;

public abstract class PlacaAparcament {

    protected int numero;
    protected boolean ocupada;
    protected Vehicle vehicle;
    protected Coordenada[] coordenades;

    public PlacaAparcament(int numero, Coordenada[] coordenades) {
        this.numero = numero;
        this.coordenades = coordenades;
        this.ocupada = false;
    }

    public boolean estaLliure() {
        return !ocupada;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public int getNumero() {
        return numero;
    }

    public void ocupar(Vehicle v) {
        this.vehicle = v;
        this.ocupada = true;
    }

    public void alliberar() {
        this.vehicle = null;
        this.ocupada = false;
    }

    public abstract boolean potAparcar(Vehicle v);
}

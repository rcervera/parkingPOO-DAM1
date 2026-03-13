package org.dam1.parking;

import java.time.Duration;
import java.time.LocalDateTime;

public class Ticket {

    private static int contador = 1;

    private int id;
    private Vehicle vehicle;
    private PlacaAparcament placa;

    private LocalDateTime horaEntrada;
    private LocalDateTime horaSortida;

    public Ticket(Vehicle v, PlacaAparcament p) {

        this.id = contador++;
        this.vehicle = v;
        this.placa = p;
        this.horaEntrada = LocalDateTime.now();
    }

    public int getId() {
        return id;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public PlacaAparcament getPlaca() {
        return placa;
    }

    public void registrarSortida() {
        horaSortida = LocalDateTime.now();
    }

    public long minutsEstada() {

        //  return Duration.between(horaEntrada, horaSortida).toMinutes();
        return Duration.between(horaEntrada, horaSortida).toSeconds();  // Per a que no faci falta esperar minuts per a que surti diferent de 0
       
    }
}
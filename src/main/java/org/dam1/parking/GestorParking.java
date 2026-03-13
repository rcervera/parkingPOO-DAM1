package org.dam1.parking;

import java.util.ArrayList;

public class GestorParking {

    public static final double PREU_MINUT = 2.0;

    private ArrayList<PlacaAparcament> places = new ArrayList<>();
    private ArrayList<Ticket> tickets = new ArrayList<>();

    public void afegirPlaca(PlacaAparcament p) {
        places.add(p);
    }

    public Ticket aparcarVehicle(Vehicle v) {

        for (PlacaAparcament p : places) {

            if (p.estaLliure() && p.potAparcar(v)) {

                p.ocupar(v);

                Ticket t = new Ticket(v, p);
                tickets.add(t);

                return t;
            }
        }

        return null;
    }

    public Ticket buscarTicket(int id) {

        for (Ticket t : tickets) {
            if (t.getId() == id) {
                return t;
            }
        }

        return null;
    }

    public double desaparcar(int idTicket) {

        Ticket t = buscarTicket(idTicket);

        if (t == null) {
            return -1;
        }

        t.registrarSortida();

        long minuts = t.minutsEstada();

        PlacaAparcament p = t.getPlaca();
        p.alliberar();

        tickets.remove(t);

        return minuts * PREU_MINUT;
    }

    public void mostrarEstat() {

        for (PlacaAparcament p : places) {

            if (p.estaLliure()) {
                System.out.println("Plaça " + p.getNumero() + " - LLIURE");
            } else {
                System.out.println("Plaça " + p.getNumero() + " - OCUPADA per " +
                        p.getVehicle().getMatricula());
            }
        }
    }
}
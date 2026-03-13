/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package org.dam1.parking;




import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        GestorParking gestor = new GestorParking();

        Coordenada[] coords = {
                new Coordenada(0,0),
                new Coordenada(2,0),
                new Coordenada(2,1),
                new Coordenada(0,1)
        };

        for(int i=1;i<=5;i++){
            gestor.afegirPlaca(new PlacaRegular(i, coords));
        }

        for(int i=6;i<=10;i++){
            gestor.afegirPlaca(new PlacaCompacta(i, coords));
        }

        while(true){

            System.out.println("\n1 Aparcar vehicle");
            System.out.println("2 Desaparcar vehicle");
            System.out.println("3 Mostrar estat");

            int op = sc.nextInt();

            if(op==1){

                System.out.println("Tipus (1 moto / 2 cotxe)");
                int tipus = sc.nextInt();

                System.out.println("Matricula:");
                String mat = sc.next();

                Vehicle v;

                if(tipus==1){
                    v = new Motocicleta(mat);
                }else{
                    v = new Cotxe(mat);
                }

                Ticket t = gestor.aparcarVehicle(v);

                if(t==null){
                    System.out.println("No hi ha places disponibles");
                }else{
                    System.out.println("Vehicle aparcat. Ticket id: "+t.getId());
                }

            }

            if(op==2){

                System.out.println("Id ticket:");
                int id = sc.nextInt();

                double preu = gestor.desaparcar(id);

                if(preu==-1){
                    System.out.println("Ticket no valid");
                }else{
                    System.out.println("Preu a pagar: "+preu+"€");
                }

            }

            if(op==3){
                gestor.mostrarEstat();
            }
        }
    }
}
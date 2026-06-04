package Domain;

import Metado.Carro;

public class Carroteste01 {
    public static void main(String[] args) {

        Carro c1 = new Carro("BMW", 280);
        Carro c2 = new Carro(" Mercedes ", 275);
        Carro c3 = new Carro(" Audi ", 290);

        Carro.setVelocidadelimite(180);

        c1.imprimir();
        c2.imprimir();
        c3.imprimir();
    }
}
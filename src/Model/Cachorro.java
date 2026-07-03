package Model;

import Interface.Adestramento;

public class Cachorro extends Animal implements Adestramento {

    public void latir(){
        System.out.println("Au Au");
    }

    @Override
    public void treinar() {
        System.out.println("Dando petisco...");
    }

    @Override
    public void mostrarTruque() {
        System.out.println("Deitar");
    }

    @Override
    public void apresentacao() {
        System.out.println("Rolar");
        System.out.println("Dar Patinha");
    }
}
package Model;

import Interface.Adestramento;

public class Gato extends Animal implements Adestramento {

    public void miar(){
        System.out.println("Miau");
    }

    @Override
    public void treinar() {
        System.out.println("Peixinho ai que delicia...");
    }

    @Override
    public void mostrarTruque() {
        System.out.println("Passar no vão da perna");
    }

    @Override
    public void apresentacao() {
        System.out.println("Passar no vão da perna");
        System.out.println("Cambalhota");
        System.out.println("Explica a teroria do caos");
    }
}
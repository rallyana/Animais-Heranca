import Model.Animal;
import Model.Cachorro;
import Model.Gato;


public class Main {
    public static void main(String[] args) {
        System.out.println("-----------------Pitoco--------------");
        Cachorro pitoco = new Cachorro();
        pitoco.treinar();
        pitoco.mostrarTruque();
        pitoco.apresentacao();

        System.out.println("-----------------Toquinha--------------");
        Gato toquinha = new  Gato();
        toquinha.treinar();
        toquinha.mostrarTruque();
        toquinha.apresentacao();
    }
}
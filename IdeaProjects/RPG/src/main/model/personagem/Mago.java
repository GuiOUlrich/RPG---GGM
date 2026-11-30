package main.model.personagem;

public class Mago extends Personagem {
    public Mago(String nome) {
        super(nome);
    }
    @Override
    public void atacar(){
        System.out.println(" lança fogo!");
    }
}

package main.model.personagem;

public class Barril implements Atacavel{
    public int resistencia = 50;

    @Override
    public void receberDano(int dano) {
        resistencia = resistencia - dano;
    }
}

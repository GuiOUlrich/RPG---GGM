package main.model.personagem;

public class Arqueiro extends Personagem {
    public Arqueiro(String nome) {
        super(nome);
    }

    @Override
    public void atacar() {
        System.out.println(this.nome + " dispara!");
    }

    @Override
    public void habilidadeEspecial() {
        System.out.println(nome + " dispara flechas flamejantes!");
    }
}

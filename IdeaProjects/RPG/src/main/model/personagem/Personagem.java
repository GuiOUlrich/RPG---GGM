package main.model.personagem;

public abstract class Personagem {
    protected String nome;
    protected int vida = 100;

    public void receberDano(int dano) {
        vida = vida - dano;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getVida() {
        return vida;
    }

    public void setVida(int vida) {
        this.vida = vida;
    }

    public void atacar(){
        System.out.println(this.nome + " ataca!");
    }

    public abstract void habilidadeEspecial();

    public static int total = 0;
    public final int id;

    public Personagem (String nome){
        this.nome = nome;
        total = total + 1;
        id = total;
    }
}

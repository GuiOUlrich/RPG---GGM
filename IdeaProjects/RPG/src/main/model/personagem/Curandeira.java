package main.model.personagem;

public class Curandeira extends Personagem{
    public Curandeira(String nome) {
        super(nome);
    }
    @Override
    public void atacar(){
        super.atacar();
        System.out.println("...e cura!");
    }
    @Override
    public void habilidadeEspecial() {
        System.out.println(nome + " conjura area de cura!");
    }
}

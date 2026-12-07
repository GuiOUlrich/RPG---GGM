package main;

import main.model.personagem.Arqueiro;
import main.model.personagem.Curandeira;
import main.model.personagem.Mago;
import main.model.personagem.Personagem;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Personagem> equipe = List.of(
                new Arqueiro("Oliver"),
                new Curandeira("Mimosa"),
                new Mago("Yuno")
        );

        for (Personagem p : equipe) {
            p.atacar();
            p.habilidadeEspecial();
        }
        System.out.println(Personagem.total);

        //a primeira linha compila e a segunda da erro
    }
}

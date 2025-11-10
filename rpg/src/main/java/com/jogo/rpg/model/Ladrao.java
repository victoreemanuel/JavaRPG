package com.jogo.rpg.model;

import java.util.Random;

public class Ladrao extends Classe {
    private boolean invisivel = false;

    public Ladrao() {
        nome = "Ladrão";
        vida = 95;
        ataque = 22;
        defesa = 9;
        cura = 8;
        taxaSucesso = 0.7;
    }

    @Override
    public String atacar(Classe adversario) {
        Random random = new Random();
        if (acaoBemSucedida()) {
            boolean critico = random.nextDouble() <= 0.3;
            int danoBase = ataque - adversario.defesa;
            int dano = critico ? danoBase * 2 : danoBase;

            adversario.vida -= Math.max(0, dano);
            adversario.podeCurar = true;

            if (critico) {
                return nome + " atacou pelas sombras e causou " + dano + " de dano crítico!";
            } else {
                return nome + " atacou furtivamente causando " + dano + " de dano!";
            }
        } else {
            return nome + " tentou atacar, mas foi detectado!";
        }
    }

    public String roubar(Classe adversario) {
        Random random = new Random();
        if (acaoBemSucedida()) {
            int roubado = random.nextInt(15) + 10;
            adversario.vida -= roubado;
            this.vida += roubado;
            return nome + " roubou " + roubado + " pontos de vida de " + adversario.getNome() + "!";
        } else {
            return nome + " tentou roubar, mas foi pego em flagrante!";
        }
    }

    public String ficarInvisivel() {
        if (acaoBemSucedida()) {
            invisivel = true;
            defesa += 5;
            return nome + " desapareceu nas sombras!";
        } else {
            return nome + " tentou ficar invisível, mas falhou!";
        }
    }

    public void revelar() {
        invisivel = false;
        defesa = 9;
    }

    public boolean isInvisivel() {
        return invisivel;
    }
}
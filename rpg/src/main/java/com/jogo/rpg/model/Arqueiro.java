package com.jogo.rpg.model;

import lombok.Getter;

import java.util.Random;

public class Arqueiro extends Classe {
    @Getter
    private int flechas = 10;
    private boolean miraPrecisa = false;
    private int turnosImune = 0;

    public Arqueiro() {
        nome = "Arqueiro";
        vida = 100;
        ataque = 20;
        defesa = 12;
        cura = 12;
        taxaSucesso = 0.85;
    }

    @Override
    public String atacar(Classe adversario) {
        if (flechas > 0) {
            flechas--;

            if (miraPrecisa) {
                int dano = Math.max(0, (ataque + 5) - adversario.defesa);
                adversario.vida -= dano;
                adversario.podeCurar = true;
                miraPrecisa = false;
                return nome + " acertou um tiro PRECISO causando " + dano + " de dano!";
            }

            return super.atacar(adversario) + " (flechas: " + flechas + ")";
        } else {
            int dano = Math.max(0, 8 - adversario.defesa);
            adversario.vida -= dano;
            return nome + " atacou com adaga causando " + dano + " de dano (sem flechas)!";
        }
    }

    public String tiroCerteiro(Classe adversario) {
        if (flechas > 0) {
            flechas--;

            if (acaoBemSucedida()) {
                int dano = Math.max(0, (ataque * 2) - adversario.defesa);
                adversario.vida -= dano;
                turnosImune = 1;
                return nome + " acertou um TIRO CERTEIRO causando " + dano + " de dano! (Imunidade ativada)";
            } else {
                return nome + " errou o tiro certeiro!";
            }
        } else {
            return nome + " não tem flechas para Tiro Certeiro!";
        }
    }

    public String prepararMira() {
        if (acaoBemSucedida()) {
            miraPrecisa = true;
            return nome + " preparou a mira! Próximo ataque não pode errar!";
        } else {
            return nome + " tentou preparar a mira, mas se distraiu!";
        }
    }

    public void finalizarTurno() {
        if (turnosImune > 0) {
            turnosImune--;
        }
        Random random = new Random();
        if (random.nextDouble() <= 0.3 && flechas < 10) {
            flechas++;
        }
    }

    public boolean isImune() {
        return turnosImune > 0;
    }

    public void recuperarFlechas(int quantidade) {
        flechas = Math.min(10, flechas + quantidade);
    }
}
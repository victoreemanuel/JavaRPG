package com.jogo.rpg.model;

import lombok.Getter;

import java.util.Random;

public abstract class Classe {
    @Getter
    protected String nome;
    @Getter
    public int vida;
    protected int ataque;
    protected int defesa;
    protected int cura;
    protected double taxaSucesso;
    protected boolean podeCurar = true;

    private final Random random = new Random();

    public boolean acaoBemSucedida() {
        return random.nextDouble() <= taxaSucesso;
    }

    public String atacar(Classe adversario) {
        if (!acaoBemSucedida()) {
            return nome + " tentou atacar, mas errou!";
        }

        int dano = Math.max(0, ataque - adversario.defesa);
        adversario.vida -= dano;
        adversario.podeCurar = true;
        return nome + " atacou e causou " + dano + " de dano!";
    }

    public String curar() {
        if (!podeCurar) {
            return nome + " não pode se curar duas vezes seguidas!";
        }

        if (!acaoBemSucedida()) {
            podeCurar = false;
            return nome + " tentou se curar, mas falhou!";
        }

        vida += cura;
        podeCurar = false;
        return nome + " se curou em " + cura + " pontos de vida!";
    }

    public boolean estaVivo() {
        return vida > 0;
    }
}
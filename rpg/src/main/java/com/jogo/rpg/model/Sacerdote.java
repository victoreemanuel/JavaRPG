package com.jogo.rpg.model;

import java.util.Random;

public class Sacerdote extends Classe {
    public Sacerdote() {
        nome = "Sacerdote";
        vida = 80;
        ataque = 12;
        defesa = 10;
        cura = 30;
        taxaSucesso = 0.8;
    }

    @Override
    public String curar() {
        Random random = new Random();
        if (!podeCurar) {
            return nome + " não pode invocar a cura divina novamente tão cedo!";
        }

        if (!acaoBemSucedida()) {
            podeCurar = false;
            return nome + " invocou os deuses, mas não obteve resposta!";
        }

        int curaExtra = random.nextInt(10) + 5;
        int curaTotal = cura + curaExtra;
        vida += curaTotal;
        podeCurar = false;
        return nome + " invocou a cura divina e recuperou " + curaTotal + " pontos de vida!";
    }

    public String reviver(Classe aliado) {
        if (!aliado.estaVivo() && acaoBemSucedida()) {
            aliado.vida = aliado.vida / 2;
            return nome + " realizou um milagre e reviveu " + aliado.getNome() + "!";
        }
        return nome + " tentou reviver " + aliado.getNome() + ", mas falhou!";
    }
}
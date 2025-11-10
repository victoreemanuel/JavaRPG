package com.jogo.rpg.model;

import lombok.Getter;

public class Mago extends Classe {
    @Getter
    private int mana = 100;

    public Mago() {
        nome = "Mago";
        vida = 90;
        ataque = 35;
        defesa = 8;
        cura = 20;
        taxaSucesso = 0.75;
    }

    @Override
    public String atacar(Classe adversario) {
        if (mana >= 20) {
            mana -= 20;
            return ataqueMagico(adversario);
        } else {
            int dano = Math.max(0, 10 - adversario.defesa);
            adversario.vida -= dano;
            return nome + " atacou com cajado causando " + dano + " de dano (sem mana)!";
        }
    }

    private String ataqueMagico(Classe adversario) {
        if (!acaoBemSucedida()) {
            return nome + " conjurou uma magia, mas ela falhou!";
        }

        int dano = Math.max(0, ataque - adversario.defesa);
        adversario.vida -= dano;
        adversario.podeCurar = true;
        return nome + " lançou um feitiço causando " + dano + " de dano mágico!";
    }

    public String bolaDeFogo(Classe adversario) {
        if (mana >= 40) {
            mana -= 40;

            if (acaoBemSucedida()) {
                int dano = (ataque * 3) - adversario.defesa;
                adversario.vida -= Math.max(0, dano);
                return nome + " lançou BOLA DE FOGO causando " + dano + " de dano incendiário!";
            } else {
                int danoRecoil = ataque / 2;
                this.vida -= danoRecoil;
                return nome + " perdeu o controle da magia e se queimou por " + danoRecoil + " de dano!";
            }
        } else {
            return nome + " não tem mana suficiente para Bola de Fogo!";
        }
    }

    public String curarMagica() {
        if (mana >= 25) {
            mana -= 25;
            return super.curar() + " (cura mágica)";
        } else {
            return nome + " não tem mana para curar magicamente!";
        }
    }

    public void recuperarMana(int pontos) {
        mana = Math.min(100, mana + pontos);
    }
}
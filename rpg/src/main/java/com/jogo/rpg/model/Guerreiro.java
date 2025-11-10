package com.jogo.rpg.model;

import lombok.Getter;

public class Guerreiro extends Classe {
    @Getter
    private boolean furiaAtivada = false;
    private int turnosFuria = 0;

    public Guerreiro() {
        nome = "Guerreiro";
        vida = 120;
        ataque = 25;
        defesa = 15;
        cura = 10;
        taxaSucesso = 0.9;
    }

    @Override
    public String atacar(Classe adversario) {
        if (furiaAtivada) {
            String resultado = super.atacar(adversario);
            if (resultado.contains("causou")) {
                adversario.vida -= (ataque - adversario.defesa);
                return resultado.replace("causou", "atacou com FÚRIA e causou") + " (Dano dobrado!)";
            }
            return resultado;
        }

        return super.atacar(adversario);
    }

    public String ataqueComFuria() {
        if (acaoBemSucedida()) {
            furiaAtivada = true;
            turnosFuria = 2;
            defesa -= 5;
            return nome + " entrou em FÚRIA! Ataque dobrado por 2 turnos!";
        } else {
            podeCurar = false;
            return nome + " tentou entrar em fúria, mas falhou e ficou exausto!";
        }
    }

    public void finalizarTurno() {
        if (furiaAtivada) {
            turnosFuria--;
            if (turnosFuria <= 0) {
                furiaAtivada = false;
                defesa = 15;
            }
        }
    }
}
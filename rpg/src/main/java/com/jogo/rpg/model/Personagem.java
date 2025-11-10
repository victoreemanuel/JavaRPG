package com.jogo.rpg.model;

import lombok.Getter;
import lombok.Setter;



@Getter
@Setter
public class Personagem {
    private String nome;
    private String classe;
    private int vida;
    private int maxVida;
    private boolean imune;
    private boolean semCura;
    private int turnosSemCura;
    private boolean morto;
    private boolean reviveu;

    public Personagem() {
        this.vida = 100;
        this.maxVida = 100;
        this.imune = false;
        this.semCura = false;
        this.turnosSemCura = 0;
        this.morto = false;
        this.reviveu = false;

    }
}
package com.jogo.rpg.dto;


import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class PersonagemDTO {
    private String nome;
    private String classe;
    private int vida;
    private int maxVida;
    private boolean semCura;
    private int turnosSemCura;
    private boolean imune;
    private boolean morto;
    private boolean reviveu;

}
package com.jogo.rpg.dto;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class TurnoRequest {
    private PersonagemDTO jogador;
    private PersonagemDTO inimigo;
    private AcaoDTO acao;

}
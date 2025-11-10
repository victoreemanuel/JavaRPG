package com.jogo.rpg.controller;

import com.jogo.rpg.dto.TurnoRequest;
import com.jogo.rpg.dto.PersonagemDTO;
import com.jogo.rpg.model.Personagem;
import com.jogo.rpg.service.JogoService;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/jogo")
@CrossOrigin(origins = "*")
public class JogoController {
    private final JogoService service;

    public JogoController(JogoService service) {
        this.service = service;
    }

    @PostMapping("/turno")
    public Map<String, Object> turno(@RequestBody TurnoRequest request) {
        try {
            if (request == null) {
                return criarRespostaErro("Requisição inválida");
            }

            if (request.getJogador() == null || request.getInimigo() == null) {
                return criarRespostaErro("Dados do jogador ou inimigo não encontrados");
            }

            if (request.getAcao() == null) {
                return criarRespostaErro("Ação não especificada");
            }

            Personagem jogador = converterParaPersonagem(request.getJogador());
            Personagem inimigo = converterParaPersonagem(request.getInimigo());
            String acao = request.getAcao().getNome();

            String msgJogador = "";
            switch (acao) {
                case "ataque":
                    msgJogador = service.atacar(jogador, inimigo);
                    break;
                case "cura":
                    msgJogador = service.curar(jogador);
                    break;
                case "especial":
                    msgJogador = service.ataqueEspecial(jogador, inimigo);
                    break;
                default:
                    msgJogador = "Ação desconhecida: " + acao;
            }

            String msgInimigo = service.acaoInimigo(inimigo, jogador);

            atualizarDTO(request.getJogador(), jogador);
            atualizarDTO(request.getInimigo(), inimigo);

            return criarRespostaSucesso(msgJogador + "\n" + msgInimigo, request.getJogador(), request.getInimigo());

        } catch (Exception e) {
            return criarRespostaErro("Erro interno: " + e.getMessage());
        }
    }

    private Personagem converterParaPersonagem(PersonagemDTO dto) {
        Personagem personagem = new Personagem();
        personagem.setNome(dto.getNome());
        personagem.setClasse(dto.getClasse());
        personagem.setVida(dto.getVida());
        personagem.setMaxVida(dto.getMaxVida());
        personagem.setImune(dto.isImune());
        personagem.setSemCura(dto.isSemCura());
        personagem.setTurnosSemCura(dto.getTurnosSemCura());
        personagem.setMorto(dto.isMorto());
        personagem.setReviveu(dto.isReviveu());
        return personagem;
    }

    private void atualizarDTO(PersonagemDTO dto, Personagem personagem) {
        dto.setVida(personagem.getVida());
        dto.setImune(personagem.isImune());
        dto.setSemCura(personagem.isSemCura());
        dto.setTurnosSemCura(personagem.getTurnosSemCura());
        dto.setMorto(personagem.isMorto());
        dto.setReviveu(personagem.isReviveu());
    }

    private Map<String, Object> criarRespostaSucesso(String mensagem, PersonagemDTO jogador, PersonagemDTO inimigo) {
        Map<String, Object> response = new HashMap<>();
        response.put("mensagem", mensagem);
        response.put("jogador", jogador);
        response.put("inimigo", inimigo);
        response.put("sucesso", true);
        return response;
    }

    private Map<String, Object> criarRespostaErro(String mensagem) {
        Map<String, Object> response = new HashMap<>();
        response.put("mensagem", mensagem);
        response.put("sucesso", false);
        return response;
    }
}
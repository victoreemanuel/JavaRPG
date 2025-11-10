package com.jogo.rpg.service;

import com.jogo.rpg.model.Personagem;
import org.springframework.stereotype.Service;
import java.util.Random;
import java.util.HashMap;
import java.util.Map;

@Service
public class JogoService {
    private final Random random = new Random();
    private Map<String, String> ultimasAcoes = new HashMap<>();

    public int calcularDano(Personagem p) {
        return switch (p.getClasse().toLowerCase()) {
            case "guerreiro" -> random.nextInt(11) + 20;
            case "mago" -> random.nextInt(16) + 15;
            case "arqueiro" -> random.nextInt(11) + 18;
            case "sacerdote" -> random.nextInt(6) + 8;
            case "ladrão" -> random.nextInt(11) + 15;
            default -> 10;
        };
    }

    public int calcularCura(Personagem p) {
        return switch (p.getClasse().toLowerCase()) {
            case "guerreiro" -> random.nextInt(11) + 15;
            case "mago" -> random.nextInt(16) + 10;
            case "arqueiro" -> random.nextInt(16) + 10;
            case "sacerdote" -> random.nextInt(21) + 25;
            case "ladrão" -> random.nextInt(11) + 10;
            default -> 15;
        };
    }

    public String atacar(Personagem atacante, Personagem alvo) {
        String chaveAtacante = atacante.getNome() + "_" + atacante.getClasse();

        if (alvo.isImune()) {
            alvo.setImune(false);
            ultimasAcoes.put(chaveAtacante, "ataque");
            return atacante.getNome() + " atacou, mas " + alvo.getNome() + " estava imune!";
        }

        int dano = calcularDano(atacante);
        int vidaAnterior = alvo.getVida();
        alvo.setVida(Math.max(0, alvo.getVida() - dano));

        String mensagemSantuario = verificarSantuario(alvo, vidaAnterior);
        String mensagemPrincipal = atacante.getNome() + " atacou causando " + dano + " de dano!";

        ultimasAcoes.put(chaveAtacante, "ataque");

        if (mensagemSantuario != null) {
            return mensagemPrincipal + "\n" + mensagemSantuario;
        }
        return mensagemPrincipal;
    }

    public String curar(Personagem p) {
        String chave = p.getNome() + "_" + p.getClasse();

        if ("cura".equals(ultimasAcoes.get(chave))) {
            return p.getNome() + " não pode se curar dois turnos seguidos!";
        }

        if (p.isSemCura()) {
            p.setTurnosSemCura(p.getTurnosSemCura() - 1);
            if (p.getTurnosSemCura() <= 0) p.setSemCura(false);
            return p.getNome() + " não pode se curar neste turno.";
        }

        int valor = calcularCura(p);
        p.setVida(Math.min(p.getMaxVida(), p.getVida() + valor));
        ultimasAcoes.put(chave, "cura");
        return p.getNome() + " curou " + valor + " de vida!";
    }

    public String ataqueEspecial(Personagem atacante, Personagem alvo) {
        String chaveAtacante = atacante.getNome() + "_" + atacante.getClasse();
        String classe = atacante.getClasse().toLowerCase();

        switch (classe) {
            case "guerreiro":
                if (random.nextBoolean()) {
                    int dano = calcularDano(atacante) * 2;
                    int vidaAnterior = alvo.getVida();
                    alvo.setVida(Math.max(0, alvo.getVida() - dano));
                    atacante.setSemCura(true);
                    atacante.setTurnosSemCura(2);

                    String mensagemSantuario = verificarSantuario(alvo, vidaAnterior);
                    String mensagemPrincipal = atacante.getNome() + " atacou com Fúria causando " + dano + " de dano!";

                    ultimasAcoes.put(chaveAtacante, "especial");

                    if (mensagemSantuario != null) {
                        return mensagemPrincipal + "\n" + mensagemSantuario;
                    }
                    return mensagemPrincipal;
                } else {
                    atacante.setSemCura(true);
                    atacante.setTurnosSemCura(2);
                    ultimasAcoes.put(chaveAtacante, "especial");
                    return atacante.getNome() + " errou o ataque e ficou exausto por 2 turnos!";
                }

            case "mago":
                if (random.nextBoolean()) {
                    int dano = calcularDano(atacante) * 3;
                    int vidaAnterior = alvo.getVida();
                    alvo.setVida(Math.max(0, alvo.getVida() - dano));

                    String mensagemSantuario = verificarSantuario(alvo, vidaAnterior);
                    String mensagemPrincipal = atacante.getNome() + " lançou Bola de Fogo e causou " + dano + " de dano!";

                    ultimasAcoes.put(chaveAtacante, "especial");

                    if (mensagemSantuario != null) {
                        return mensagemPrincipal + "\n" + mensagemSantuario;
                    }
                    return mensagemPrincipal;
                } else {
                    int dano = calcularDano(atacante);
                    atacante.setVida(Math.max(0, atacante.getVida() - dano));
                    ultimasAcoes.put(chaveAtacante, "especial");
                    return atacante.getNome() + " errou e se queimou causando " + dano + " a si mesmo!";
                }

            case "arqueiro":
                if (alvo.isImune()) {
                    alvo.setImune(false);
                    ultimasAcoes.put(chaveAtacante, "especial");
                    return atacante.getNome() + " atacou, mas " + alvo.getNome() + " estava imune!";
                }

                if (random.nextBoolean()) {
                    int danoBase = calcularDano(atacante);
                    int danoReduzido = (int) (danoBase * 0.5);
                    int vidaAnterior = alvo.getVida();
                    alvo.setVida(Math.max(0, alvo.getVida() - danoReduzido));

                    String mensagemSantuario = verificarSantuario(alvo, vidaAnterior);
                    String mensagemPrincipal = atacante.getNome() + " usou Tiro Preciso causando " + danoReduzido + " de dano (50% menos) e não sofrerá dano no próximo turno!";

                    ultimasAcoes.put(chaveAtacante, "especial");

                    if (mensagemSantuario != null) {
                        return mensagemPrincipal + "\n" + mensagemSantuario;
                    }
                    return mensagemPrincipal;
                } else {
                    ultimasAcoes.put(chaveAtacante, "especial");
                    return atacante.getNome() + " errou o Tiro Preciso!";
                }

            case "ladrão":
                if (alvo.isImune()) {
                    alvo.setImune(false);
                    ultimasAcoes.put(chaveAtacante, "especial");
                    return atacante.getNome() + " tentou roubar, mas " + alvo.getNome() + " estava imune!";
                }

                if (random.nextBoolean()) {
                    int dano = calcularDano(atacante);
                    int vidaAnterior = alvo.getVida();
                    alvo.setVida(Math.max(0, alvo.getVida() - dano));
                    int roubo = (int) (dano * 0.2);
                    atacante.setVida(Math.min(atacante.getMaxVida(), atacante.getVida() + roubo));

                    String mensagemSantuario = verificarSantuario(alvo, vidaAnterior);
                    String mensagemPrincipal = atacante.getNome() + " usou Roubar, causou " + dano + " de dano e recuperou " + roubo + " de vida!";

                    ultimasAcoes.put(chaveAtacante, "especial");

                    if (mensagemSantuario != null) {
                        return mensagemPrincipal + "\n" + mensagemSantuario;
                    }
                    return mensagemPrincipal;
                } else {
                    ultimasAcoes.put(chaveAtacante, "especial");
                    return atacante.getNome() + " falhou em Roubar!";
                }

            case "sacerdote":
                ultimasAcoes.put(chaveAtacante, "especial");
                return "🙏 O Santuário está ativo! Se " + atacante.getNome() + " morrer, terá 50% de chance de reviver automaticamente com metade da vida.";

            default:
                ultimasAcoes.put(chaveAtacante, "especial");
                return "Classe sem ataque especial definido.";
        }
    }

    private String verificarSantuario(Personagem personagem, int vidaAnterior) {
        if (personagem.getVida() <= 0 && vidaAnterior > 0 &&
                personagem.getClasse().equalsIgnoreCase("sacerdote") &&
                !personagem.isReviveu()) {

            if (random.nextBoolean()) {
                int vidaRevivida = personagem.getMaxVida() / 2;
                personagem.setVida(vidaRevivida);
                personagem.setReviveu(true);
                return "✨ " + personagem.getNome() + " foi abençoado pelo Santuário e reviveu com " + vidaRevivida + " de vida!";
            } else {
                return "❌ O Santuário não conseguiu abençoar " + personagem.getNome() + "...";
            }
        }
        return null;
    }

    public String acaoInimigo(Personagem inimigo, Personagem jogador) {
        if (inimigo.getVida() <= 0) return inimigo.getNome() + " foi derrotado!";
        if (jogador.getVida() <= 0) return jogador.getNome() + " foi derrotado!";

        boolean podeCurar = inimigo.getVida() <= (inimigo.getMaxVida() / 2) && random.nextBoolean();
        boolean usarEspecial = random.nextDouble() <= 0.3;

        String msg;

        if (usarEspecial) {
            msg = ataqueEspecial(inimigo, jogador);
        } else if (podeCurar) {
            msg = curar(inimigo);
        } else {
            msg = atacar(inimigo, jogador);
        }

        return msg;
    }
}
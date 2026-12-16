import java.util.ArrayList;

public class Partida {
    private int rodada = 0;
    private int turno = 0;
    private Tabuleiro tabuleiro;
    private ArrayList<Jogador> jogadores = new ArrayList<>();

    public ArrayList<Jogador> getJogadores() {
        return jogadores;
    }


    public Partida(Jogador j1, Jogador j2) {
        this.tabuleiro = new Tabuleiro();
        this.jogadores.add(j1);
        this.jogadores.add(j2);
        // o primeiro jogador fica com as torres brancas e o segundo com as pretas
        if (j1 != null) {
            j1.setCor("Branco");
            j1.setPontos(0);
        }
        if (j2 != null) {
            j2.setCor("Preto");
            j2.setPontos(0);
        }
    }

    public Jogador jogadorTurno() {
        return jogadores.get(turno % 2);
    }

    public Jogador adversarioTurno() {
        return jogadores.get((turno + 1) % 2);
    }

    public Jogador jogadorRodada() {
        return jogadores.get(rodada % 2);
    }

    public Jogador adversarioRodada() {
        return jogadores.get((rodada + 1) % 2);
    }

    public void trocarTurno() {
        turno++;
    }

    public void trocarRodada(){
        rodada++;
        turno=rodada%2;
    }

    public boolean verificaCor(Unidade unidade) {
        return !unidade.getCor().equals(jogadorTurno().getCor());
    }

    public void addJogador(Jogador jogador) {
        if (jogadores.size() == 0) {
            jogador.setCor("Branco");
        } else {
            jogador.setCor("Preto");
        }
        jogadores.add(jogador);

    }

    public static final int TORRES_PARA_VENCER = 7;

    /**
     * Quem venceu a batalha da rodada: o atacante, se o mago do dono da
     * torre chegou a zero de vida; o dono da torre, se foi o mago do
     * atacante; ou null se a batalha ainda não acabou.
     */
    public Jogador vencedorDaBatalha() {
        Jogador atacante = jogadorRodada();
        Jogador dono = adversarioRodada();
        if (dono.getMago().getVida() <= 0) {
            return atacante;
        }
        if (atacante.getMago().getVida() <= 0) {
            return dono;
        }
        return null;
    }

    public void conquistarTorre(Jogador jogador, Unidade torre) {
        jogador.vencerBatalha(torre);
        jogador.setPontos(jogador.getPontos() + 1);
    }

    /**
     * Vence a partida quem conquistar todas as torres do adversário.
     */
    public Jogador vencedorDaPartida() {
        for (Jogador jogador : jogadores) {
            if (jogador.getPontos() >= TORRES_PARA_VENCER) {
                return jogador;
            }
        }
        return null;
    }

    public Tabuleiro getTabuleiro() {
        return tabuleiro;
    }
}

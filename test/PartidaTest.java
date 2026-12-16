import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;

public class PartidaTest {

    private Jogador ana;
    private Jogador bia;
    private Partida partida;

    @Before
    public void criarPartida() {
        ana = new Jogador("Ana", "111");
        bia = new Jogador("Bia", "222");
        partida = new Partida(ana, bia);
    }

    private Unidade torreNaPosicao(int numero) {
        return partida.getTabuleiro().getPosicoes().get(numero - 1).getUnidade();
    }

    @Test
    public void primeiroJogadorFicaComAsBrancasESegundoComAsPretas() {
        assertEquals("Branco", ana.getCor());
        assertEquals("Preto", bia.getCor());
    }

    @Test
    public void cadaLadoComecaComSeteTorres() {
        int brancas = 0, pretas = 0;
        for (Posicao posicao : partida.getTabuleiro().getPosicoes()) {
            if (posicao.getUnidade() != null) {
                if (posicao.getUnidade().getCor().equals("Branco")) {
                    brancas++;
                } else {
                    pretas++;
                }
            }
        }
        assertEquals(Partida.TORRES_PARA_VENCER, brancas);
        assertEquals(Partida.TORRES_PARA_VENCER, pretas);
    }

    @Test
    public void jogadorSoPodeAtacarTorreDoAdversario() {
        assertSame(ana, partida.jogadorTurno());
        assertTrue(partida.verificaCor(torreNaPosicao(38)));   // torre preta
        assertFalse(partida.verificaCor(torreNaPosicao(4)));   // torre branca
    }

    @Test
    public void turnosERodadasAlternamEntreOsJogadores() {
        assertSame(ana, partida.jogadorRodada());
        partida.trocarTurno();
        assertSame(bia, partida.jogadorTurno());
        partida.trocarRodada();
        assertSame(bia, partida.jogadorRodada());
        assertSame(bia, partida.jogadorTurno());
    }

    @Test
    public void atacanteVenceQuandoOMagoDoDonoDaTorreMorre() {
        ana.setMago(new MagoGaladriel());
        bia.setMago(new MagoGaladriel());
        assertNull(partida.vencedorDaBatalha());

        bia.getMago().setVida(0);
        assertSame(ana, partida.vencedorDaBatalha());
    }

    @Test
    public void donoDaTorreVenceQuandoOMagoDoAtacanteMorre() {
        ana.setMago(new MagoGandalf());
        bia.setMago(new MagoSaruman());
        ana.getMago().setVida(-5);
        assertSame(bia, partida.vencedorDaBatalha());
    }

    @Test
    public void conquistarTorreDaPontoEMarcaAPosicao() {
        Unidade torre = torreNaPosicao(38);
        Posicao posicao = torre.getPosicao();

        partida.conquistarTorre(ana, torre);

        assertEquals(1, ana.getPontos());
        assertNull(posicao.getUnidade());
        assertEquals("X", posicao.getMarcacao());
    }

    @Test
    public void venceAPartidaQuemConquistaTodasAsTorres() {
        assertNull(partida.vencedorDaPartida());
        ana.setPontos(Partida.TORRES_PARA_VENCER);
        assertSame(ana, partida.vencedorDaPartida());
    }

    @Test
    public void novaPartidaZeraOsPontos() {
        ana.setPontos(5);
        new Partida(ana, bia);
        assertEquals(0, ana.getPontos());
    }
}

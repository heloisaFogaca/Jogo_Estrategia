import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class MagoTest {

    @Test
    public void gandalfComecaCom150DeVidaETresPoderes() {
        Mago gandalf = new MagoGandalf();
        assertEquals(150, gandalf.getVida());
        assertEquals(3, gandalf.getPoderes().size());
        assertTrue(gandalf.getPoder(1) instanceof Fogo);
        assertTrue(gandalf.getPoder(2) instanceof Relampago);
    }

    @Test
    public void sarumanTemGeloEMente() {
        Mago saruman = new MagoSaruman();
        assertEquals(140, saruman.getVida());
        assertTrue(saruman.getPoder(1) instanceof Gelo);
        assertTrue(saruman.getPoder(2) instanceof Mente);
    }

    @Test
    public void galadrielTemLuzETelepatia() {
        Mago galadriel = new MagoGaladriel();
        assertEquals(130, galadriel.getVida());
        assertTrue(galadriel.getPoder(1) instanceof Luz);
        assertTrue(galadriel.getPoder(2) instanceof Telepatia);
    }

    @Test
    public void ataqueTiraVidaDoAdversarioConformeODanoDoPoder() {
        Mago gandalf = new MagoGandalf();
        Mago saruman = new MagoSaruman();

        gandalf.setPoderSelecionado(1); // Fogo, 25 de dano
        gandalf.atacar(saruman);

        assertEquals(140 - 25, saruman.getVida());
        assertEquals(150, gandalf.getVida());
    }

    @Test
    public void ataquesSeguidosAcumulamDano() {
        Mago galadriel = new MagoGaladriel();
        Mago gandalf = new MagoGandalf();

        galadriel.setPoderSelecionado(1); // Luz, 35 de dano
        galadriel.atacar(gandalf);
        galadriel.atacar(gandalf);

        assertEquals(150 - 70, gandalf.getVida());
    }
}

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class PoderTest {

    @Test
    public void fogoTemDanoECongelamentoCorretos() {
        Poder fogo = new Fogo();
        assertEquals("Fogo", fogo.getElemento());
        assertEquals(25, fogo.getDano());
        assertEquals(2, fogo.getTurnosDeCongelamento());
    }

    @Test
    public void luzEOPoderMaisForte() {
        Poder luz = new Luz();
        assertEquals(35, luz.getDano());
        assertEquals(5, luz.getTurnosDeCongelamento());
    }

    @Test
    public void geloERelampagoTemMesmoDano() {
        assertEquals(new Gelo().getDano(), new Relampago().getDano());
    }

    @Test
    public void danoPadraoUsaOValorInformado() {
        Poder ataque = new DanoPadrao(18);
        assertEquals("Ataque", ataque.getElemento());
        assertEquals(18, ataque.getDano());
        assertEquals(0, ataque.getTurnosDeCongelamento());
    }
}

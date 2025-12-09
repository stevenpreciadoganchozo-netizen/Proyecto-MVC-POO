package uni1a;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class SerieDeTVTest {

    @Test
    void testAgregarTemporadaYGetTemporadas() {
        SerieDeTV serie = new SerieDeTV("MiSerie", 45, "Drama");
        Temporada t = new Temporada(1, 8, "Primera temporada");

        serie.agregarTemporada(t);

        assertNotNull(serie.getTemporadas());
        assertEquals(1, serie.getTemporadas().size());
        assertEquals(1, serie.getTemporadas().get(0).getNumeroTemporada());
    }
}

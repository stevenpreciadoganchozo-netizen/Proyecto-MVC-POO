package uni1a;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class DocumentalTest {

    @Test
    void testAgregarInvestigadorYGetInvestigadores() {
        Documental doc = new Documental("DocTest", 60, "Ciencia", "TemaX");
        Investigador inv = new Investigador("Dr. X", "Biologia");

        doc.agregarInvestigador(inv);

        assertNotNull(doc.getInvestigadores());
        assertEquals(1, doc.getInvestigadores().size());
        assertEquals("Dr. X", doc.getInvestigadores().get(0).getNombre());
    }
}

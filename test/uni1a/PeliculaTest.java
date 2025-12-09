package uni1a;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;

public class PeliculaTest {

    @Test
    void testAgregarActorNoLanzaExcepcionYMostrarDetalles() {
        Pelicula p = new Pelicula("TestMovie", 100, "Drama", "TestStudio");
        Actor a = new Actor("Actor Test", LocalDate.of(1990,1,1), "Ecuador");

        // No debe lanzar al agregar actor
        assertDoesNotThrow(() -> p.agregarActor(a));

        // Validar que realmente fue agregado
        assertTrue(
            p.getActores().stream()
             .anyMatch(x -> x.getNombre().equals("Actor Test")),
            "El actor no fue agregado correctamente"
        );

        // mostrarDetalles no debe lanzar excepciones
        assertDoesNotThrow(() -> p.mostrarDetalles());
    }
}

package uni1a;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

public class ContenidoRepositoryTest {

    @Test
    void testSaveAndLoadPeliculasRoundtrip() throws Exception {
        ContenidoRepository repo = new CsvContentRepository();

        Path tmp = Files.createTempFile("pelis_test", ".csv");
        String path = tmp.toAbsolutePath().toString();

        List<Pelicula> lista = new ArrayList<>();
        lista.add(new Pelicula("RTTest", 90, "Test", "StudioX"));

        repo.savePeliculas(path, lista);
        List<Pelicula> loaded = repo.loadPeliculas(path);

        assertNotNull(loaded);
        assertFalse(loaded.isEmpty());
        assertEquals("RTTest", loaded.get(0).getTitulo());
    }
}

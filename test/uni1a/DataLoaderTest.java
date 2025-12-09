package uni1a;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class DataLoaderTest {

    @Test
    public void testLoadAll() {

        // Repositorio real o simulado
        ContenidoRepository repo = new CsvContentRepository();

        // Estado del sistema vacío
        SystemData data = new SystemData();

        // Crear el DataLoader usando el constructor correcto
        DataLoader loader = new DataLoader(repo, data);

        // Ejecutar la carga
        loader.loadAll();

        // Validaciones
        assertNotNull(data.getPeliculas(), "Lista de películas no debe ser null");
        assertNotNull(data.getSeries(), "Lista de series no debe ser null");
        assertNotNull(data.getDocumentales(), "Lista de documentales no debe ser null");
    }
}


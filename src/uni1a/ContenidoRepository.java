package uni1a;

import java.util.List;

public interface ContenidoRepository {

    List<Pelicula> cargarPeliculas();
    List<SerieDeTV> cargarSeries();
    List<Documental> cargarDocumentales();
    void savePeliculas(String path, List<Pelicula> peliculas) throws Exception;

    List<Pelicula> loadPeliculas(String path) throws Exception;

    // ✔ Agregar este método para que DataLoader pueda usarlo
    void setBasePath(String path);
}

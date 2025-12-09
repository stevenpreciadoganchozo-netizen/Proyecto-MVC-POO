package uni1a;

public class DataLoader {

    private final ContenidoRepository repository;
    private final SystemData state;

    // Constructor correcto para tu Main
    public DataLoader(ContenidoRepository repository, SystemData state) {
        this.repository = repository;
        this.state = state;
    }

    public void loadAll() {

        // Cambiar ruta base si lo deseas
        repository.setBasePath("data/");

        // Guardamos los datos en SystemData mediante setters
        state.setPeliculas(repository.cargarPeliculas());
        state.setSeries(repository.cargarSeries());
        state.setDocumentales(repository.cargarDocumentales());
    }
}

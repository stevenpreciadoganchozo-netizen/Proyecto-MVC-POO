package uni1a;

public class AppController {

    private final DataLoader loader;
    private final ConsoleView view;
    private final SystemData state;

    public AppController(DataLoader loader, ConsoleView view, SystemData state) {
        this.loader = loader;
        this.view = view;
        this.state = state;
    }

    public void iniciar() {
        view.mostrarMensaje("Cargando datos del sistema...");
        
        // Llamamos al método correcto
        loader.loadAll();

        // Mostramos datos del estado cargado
        view.mostrarPeliculas(state);
        view.mostrarSeries(state);
        view.mostrarDocumentales(state);

        view.mostrarMensaje("\nSistema cargado correctamente.");
    }
}

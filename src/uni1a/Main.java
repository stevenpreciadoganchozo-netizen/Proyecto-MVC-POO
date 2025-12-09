package uni1a;

public class Main {

    public static void main(String[] args) {

        SystemData state = new SystemData();
        ContenidoRepository repo = new CsvContentRepository();
        DataLoader loader = new DataLoader(repo, state);
        ConsoleView view = new ConsoleView();
        AppController controller = new AppController(loader, view, state);

        controller.iniciar();
    }
}

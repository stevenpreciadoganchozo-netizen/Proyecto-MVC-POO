package uni1a;

public class ConsoleView {

    public void mostrarMensaje(String msg) {
        System.out.println(msg);
    }

    public void mostrarPeliculas(SystemData data) {
        System.out.println("\nPELÍCULAS DISPONIBLES:");
        data.getPeliculas().forEach(p -> System.out.println("- " + p.getTitulo()));
    }

    public void mostrarSeries(SystemData data) {
        System.out.println("\nSERIES DISPONIBLES:");
        data.getSeries().forEach(s -> System.out.println("- " + s.getTitulo()));
    }

    public void mostrarDocumentales(SystemData data) {
        System.out.println("\nDOCUMENTALES DISPONIBLES:");
        data.getDocumentales().forEach(d -> System.out.println("- " + d.getTitulo()));
    }
}

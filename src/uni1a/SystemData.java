package uni1a;

import java.util.ArrayList;
import java.util.List;

public class SystemData {

    private List<Pelicula> peliculas = new ArrayList<>();
    private List<SerieDeTV> series = new ArrayList<>();
    private List<Documental> documentales = new ArrayList<>();

    // Constructor vacío (necesario para el Main)
    public SystemData() {}

    public List<Pelicula> getPeliculas() {
        return peliculas;
    }

    public void setPeliculas(List<Pelicula> peliculas) {
        this.peliculas = peliculas;
    }

    public List<SerieDeTV> getSeries() {
        return series;
    }

    public void setSeries(List<SerieDeTV> series) {
        this.series = series;
    }

    public List<Documental> getDocumentales() {
        return documentales;
    }

    public void setDocumentales(List<Documental> documentales) {
        this.documentales = documentales;
    }
}

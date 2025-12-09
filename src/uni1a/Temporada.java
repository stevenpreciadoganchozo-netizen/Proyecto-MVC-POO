package uni1a;

public class Temporada {
    private int numeroTemporada;
    private int numeroEpisodios;
    private String descripcion;

    // Constructor
    public Temporada(int numeroTemporada, int numeroEpisodios, String descripcion) {
        this.numeroTemporada = numeroTemporada;
        this.numeroEpisodios = numeroEpisodios;
        this.descripcion = descripcion;
    }

    // Getters y Setters
    public int getNumeroTemporada() {
        return numeroTemporada;
    }

    public void setNumeroTemporada(int numeroTemporada) {
        this.numeroTemporada = numeroTemporada;
    }

    public int getNumeroEpisodios() {
        return numeroEpisodios;
    }

    public void setNumeroEpisodios(int numeroEpisodios) {
        this.numeroEpisodios = numeroEpisodios;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    // Método para mostrar información de la temporada
    public void mostrarInfo() {
        System.out.println("Temporada " + numeroTemporada + ": " + numeroEpisodios + " episodios. " + descripcion);
    }
}

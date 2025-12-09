package uni1a;

import java.util.ArrayList;

public class Reelsinstagram extends ContenidoAudiovisual {
    private String canal;
    private int cantidadDeLikes;
    private ArrayList<Investigador> investigadores;

    public Reelsinstagram(String titulo, int duracionEnMinutos, String genero, String creador, int cantidadDeLikes) {
        super(titulo, duracionEnMinutos, genero);
        this.canal = creador;
        this.cantidadDeLikes = cantidadDeLikes;
        this.investigadores = new ArrayList<>();
    }

    public String getCanal() {
        return canal;
    }

    public void setCanal(String canal) {
        this.canal = canal;
    }

    public int getCantidadDeLikes() {
        return cantidadDeLikes;
    }

    public void setCantidadDeLikes(int cantidadDeLikes) {
        this.cantidadDeLikes = cantidadDeLikes;
    }

    
    public void agregarInvestigador(Investigador investigador) {
        if (investigador != null && !this.investigadores.contains(investigador)) {
            this.investigadores.add(investigador);
        }
    }

    public ArrayList<Investigador> getInvestigadores() {
        return investigadores;
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("Detalles del Reel de instagram:");
        System.out.println("Título: " + getTitulo());
        System.out.println("Duración: " + getDuracionEnMinutos() + " minutos");
        System.out.println("Género: " + getGenero());
        System.out.println("Canal: " + this.canal);
        System.out.println("Likes: " + this.cantidadDeLikes);
        System.out.println();
    }
}

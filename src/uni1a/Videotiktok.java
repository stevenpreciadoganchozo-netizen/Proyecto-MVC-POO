package uni1a;

import java.util.ArrayList;

public class Videotiktok extends ContenidoAudiovisual {
    private String director;
    private boolean premiado;
    private ArrayList<Actor> actores; // en Cortometraje


    public Videotiktok(String titulo, int duracionEnMinutos, String genero, String director, boolean premiado) {
        super(titulo, duracionEnMinutos, genero);
        this.director = director;
        this.premiado = premiado;
        this.actores = new ArrayList<>();
    }

    public String getDirector() {
        return director;
    }

    public boolean isPremiado() {
        return premiado;
    }
    public void agregarActor(Actor actor) {
        if (actor != null && !this.actores.contains(actor)) {
            this.actores.add(actor);
        }
    }

    public ArrayList<Actor> getActores() {
        return actores;
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("Detalles del Video:");
        System.out.println("Título: " + getTitulo());
        System.out.println("Duración: " + getDuracionEnMinutos() + " minutos");
        System.out.println("Género: " + getGenero());
        System.out.println("Director: " + this.director);
        System.out.println("Premiado: " + (this.premiado ? "Sí" : "No"));
        if (!actores.isEmpty()) {
            System.out.println("Actores:");
            for (Actor a : actores) {
                System.out.println(" - " + a.getNombre());
            }
        }
        System.out.println();
    }
}

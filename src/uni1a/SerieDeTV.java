/**
 * Class SerieDeTV
 */
package uni1a;

import java.util.ArrayList;

public class SerieDeTV extends ContenidoAudiovisual {

    private ArrayList<Temporada> temporadas;

    public SerieDeTV(String titulo, int duracionEnMinutos, String genero) {
        super(titulo, duracionEnMinutos, genero);
        this.temporadas = new ArrayList<>();
    }

    // Método para agregar una temporada a la serie
    public void agregarTemporada(Temporada temporada) {
        this.temporadas.add(temporada);
    }

    // Mostrar detalles actualizados, incluyendo temporadas
    @Override
    public void mostrarDetalles() {
        System.out.println("Detalles de la Serie de TV:");
        System.out.println("ID: " + getId());
        System.out.println("Título: " + getTitulo());
        System.out.println("Duración en minutos: " + getDuracionEnMinutos());
        System.out.println("Género: " + getGenero());
        System.out.println("Número de Temporadas: " + temporadas.size());
        
        for (Temporada t : temporadas) {
            t.mostrarInfo();
        }
        System.out.println();
    }

    public ArrayList<Temporada> getTemporadas() {
        return temporadas;
    }

    public void setTemporadas(ArrayList<Temporada> temporadas) {
        this.temporadas = temporadas;
    }
}

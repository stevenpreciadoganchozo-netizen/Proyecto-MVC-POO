package uni1a;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

public class CsvContentRepository implements ContenidoRepository {

    // ✔ Quitamos final para permitir cambiar el path en los tests
    private String basePath = "data/";

    // ✔ Agregamos el setter para JUnit
    public void setBasePath(String path) {
        this.basePath = path;
    }

    @Override
    public List<Pelicula> cargarPeliculas() {
        List<Pelicula> peliculas = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(basePath + "peliculas.csv"))) {
            String linea;
            boolean primera = true;

            while ((linea = br.readLine()) != null) {

                if (primera) {
                    primera = false; 
                    continue; 
                }

                String[] datos = linea.split(";");

                peliculas.add(new Pelicula(
                        datos[0],                   
                        Integer.parseInt(datos[1]), 
                        datos[2],                   
                        datos[3]                    
                ));
            }
        } catch (Exception e) {
            System.out.println("Error cargando peliculas: " + e.getMessage());
        }

        return peliculas;
    }

    @Override
    public List<SerieDeTV> cargarSeries() {
        List<SerieDeTV> series = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(basePath + "series.csv"))) {
            String linea;
            boolean primera = true;

            while ((linea = br.readLine()) != null) {

                if (primera) {
                    primera = false; 
                    continue;
                }

                String[] datos = linea.split(";");

                series.add(new SerieDeTV(
                        datos[0],
                        Integer.parseInt(datos[1]),
                        datos[2]
                ));
            }

        } catch (Exception e) {
            System.out.println("Error cargando series: " + e.getMessage());
        }

        return series;
    }

    @Override
    public List<Documental> cargarDocumentales() {
        List<Documental> documentales = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(basePath + "documentales.csv"))) {
            String linea;
            boolean primera = true;

            while ((linea = br.readLine()) != null) {

                if (primera) {
                    primera = false;
                    continue;
                }

                String[] datos = linea.split(";");

                documentales.add(new Documental(
                        datos[0],
                        Integer.parseInt(datos[1]),
                        datos[2],
                        datos[3]
                ));
            }

        } catch (Exception e) {
            System.out.println("Error cargando documentales: " + e.getMessage());
        }

        return documentales;
    }
    @Override
    public void savePeliculas(String path, List<Pelicula> peliculas) throws Exception {
        try (var pw = new java.io.PrintWriter(path)) {
            pw.println("titulo;duracion;genero;estudio"); // encabezado
            for (Pelicula p : peliculas) {
                pw.println(
                    p.getTitulo() + ";" +
                    p.getDuracionEnMinutos() + ";" +
                    p.getGenero() + ";" +
                    p.getEstudio()
                );
            }
        }
    }

    @Override
    public List<Pelicula> loadPeliculas(String path) throws Exception {
        List<Pelicula> lista = new ArrayList<>();

        try (var br = new BufferedReader(new FileReader(path))) {
            String linea;
            boolean primera = true;

            while ((linea = br.readLine()) != null) {

                if (primera) { 
                    primera = false; 
                    continue; 
                }

                String[] datos = linea.split(";");

                lista.add(new Pelicula(
                    datos[0],                          // titulo
                    Integer.parseInt(datos[1]),        // duracion
                    datos[2],                          // genero
                    datos[3]                           // estudio
                ));
            }
        }

        return lista;
    }
 
}





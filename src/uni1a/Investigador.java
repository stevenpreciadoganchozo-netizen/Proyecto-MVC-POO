package uni1a;

import java.util.ArrayList;

public class Investigador {
    private String nombre;
    private String especialidad;
    private ArrayList<Actor> actores;


    // Constructor
    public Investigador(String nombre, String especialidad) {
        this.nombre = nombre;
        this.especialidad = especialidad;
        this.actores = new ArrayList<>();

    }

    // Getters y Setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    // Método para mostrar información del investigador
    public void mostrarInfo() {
        System.out.println("Investigador: " + nombre + ", Especialidad: " + especialidad);
     }
    public void agregarActor(Actor actor) {
        this.actores.add(actor);
    }

}

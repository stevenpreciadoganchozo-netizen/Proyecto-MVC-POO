package uni1a;

import java.time.LocalDate;
import java.util.Objects;

public class Actor {
    private String nombre;
    private LocalDate fechaNacimiento;
    private String nacionalidad;

    public Actor(String nombre) {
        this(nombre, null, null);
    }

    public Actor(String nombre, LocalDate fechaNacimiento, String nacionalidad) {
        this.nombre = nombre;
        this.fechaNacimiento = fechaNacimiento;
        this.nacionalidad = nacionalidad;
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public LocalDate getFechaNacimiento() { return fechaNacimiento; }
    public void setFechaNacimiento(LocalDate fechaNacimiento) { this.fechaNacimiento = fechaNacimiento; }

    public String getNacionalidad() { return nacionalidad; }
    public void setNacionalidad(String nacionalidad) { this.nacionalidad = nacionalidad; }

    @Override
    public String toString() {
        return "Actor{" +
               "nombre='" + nombre + '\'' +
               (fechaNacimiento != null ? ", fechaNacimiento=" + fechaNacimiento : "") +
               (nacionalidad != null ? ", nacionalidad='" + nacionalidad + '\'' : "") +
               '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Actor)) return false;
        Actor actor = (Actor) o;
        return Objects.equals(nombre, actor.nombre);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nombre);
    }
}

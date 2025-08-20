package mbernardoc.uea.tareasemana10;

/*
 * Esta clase representa a un ciudadano.
 * Cada ciudadano tiene un id unico y un nombre.
 * Se usan metodos equals y hashCode para trabajar en conjuntos.
 */
public class Ciudadano {
    private int id;
    private String nombre;

    public Ciudadano(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    @Override
    public String toString() {
        return "Ciudadano{" + "id=" + id + ", nombre='" + nombre + '\'' + '}';
    }

    @Override
    public int hashCode() {
        return id;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Ciudadano)) return false;
        Ciudadano other = (Ciudadano) obj;
        return this.id == other.id;
    }
}


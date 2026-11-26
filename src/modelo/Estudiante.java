package modelo;

/** Estudiante identificado por su matrícula (entero positivo). */
public class Estudiante {
    private final int matricula;
    private final String nombre;
    private final String facultad;
    private final String carrera;

    public Estudiante(int matricula, String nombre, String facultad, String carrera) {
        if (matricula <= 0) throw new IllegalArgumentException("La matrícula debe ser un entero positivo.");
        if (nombre == null || nombre.isBlank()) throw new IllegalArgumentException("El nombre no puede estar vacío.");
        if (facultad == null || facultad.isBlank()) throw new IllegalArgumentException("La facultad no puede estar vacía.");
        if (carrera == null || carrera.isBlank()) throw new IllegalArgumentException("La carrera no puede estar vacía.");
        this.matricula = matricula;
        this.nombre = nombre.trim();
        this.facultad = facultad.trim();
        this.carrera = carrera.trim();
    }

    public int getMatricula() { return matricula; }
    public String getNombre() { return nombre; }
    public String getFacultad() { return facultad; }
    public String getCarrera() { return carrera; }

    /** Etiqueta única usada como nodo hoja en el árbol académico. */
    public String etiqueta() { return matricula + " - " + nombre; }

    @Override public boolean equals(Object o) {
        return o instanceof Estudiante && ((Estudiante) o).matricula == matricula;
    }
    @Override public int hashCode() { return Integer.hashCode(matricula); }
    @Override public String toString() { return "[" + matricula + "] " + nombre + " (" + carrera + ")"; }
}

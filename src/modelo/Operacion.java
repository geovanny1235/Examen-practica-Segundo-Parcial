package modelo;

/** Operación reversible guardada en la pila de historial. */
public class Operacion {
    public enum Tipo { REGISTRO, ELIMINACION }

    private final Tipo tipo;
    private final Estudiante estudiante;

    public Operacion(Tipo tipo, Estudiante estudiante) {
        if (tipo == null || estudiante == null) throw new IllegalArgumentException("Operación inválida.");
        this.tipo = tipo;
        this.estudiante = estudiante;
    }

    public Tipo getTipo() { return tipo; }
    public Estudiante getEstudiante() { return estudiante; }

    @Override public String toString() { return tipo + " " + estudiante.getMatricula(); }
}

package modelo;

/** Solicitud de uso de equipo de laboratorio. */
public class Solicitud {
    private final int id;
    private final int matricula;
    private final String equipo;
    private final String motivo;

    public Solicitud(int id, int matricula, String equipo, String motivo) {
        this.id = id;
        this.matricula = matricula;
        this.equipo = equipo;
        this.motivo = motivo;
    }

    public int getId() { return id; }
    public int getMatricula() { return matricula; }
    public String getEquipo() { return equipo; }
    public String getMotivo() { return motivo; }

    @Override public String toString() {
        return "Solicitud#" + id + " (matrícula " + matricula + ", equipo " + equipo + ", " + motivo + ")";
    }
}

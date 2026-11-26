package servicios;

import estructuras.Cola;
import modelo.Solicitud;

/** M2: solicitudes de laboratorio atendidas en orden de llegada (FIFO). */
public class ServicioSolicitudes {

    private final Cola<Solicitud> cola = new Cola<>();
    private final GestionEstudiantes estudiantes;
    private final RedLaboratorios laboratorios;
    private int siguienteId = 1;

    public ServicioSolicitudes(GestionEstudiantes estudiantes, RedLaboratorios laboratorios) {
        if (estudiantes == null || laboratorios == null)
            throw new IllegalArgumentException("Las dependencias no pueden ser nulas.");
        this.estudiantes = estudiantes;
        this.laboratorios = laboratorios;
    }

    public Solicitud registrar(int matricula, String equipo, String motivo) {
        if (!estudiantes.existe(matricula))
            throw new IllegalArgumentException("No existe un estudiante con la matrícula " + matricula + ".");
        if (equipo == null || !laboratorios.existeEquipo(equipo))
            throw new IllegalArgumentException("El equipo no existe en la red: " + equipo);
        if (motivo == null || motivo.isBlank())
            throw new IllegalArgumentException("El motivo no puede estar vacío.");
        Solicitud s = new Solicitud(siguienteId++, matricula, equipo, motivo.trim());
        cola.encolar(s);
        return s;
    }

    public Solicitud atender() {
        if (cola.estaVacia()) throw new IllegalStateException("No hay solicitudes pendientes.");
        return cola.desencolar();
    }

    public int pendientes() { return cola.tamano(); }
    public String mostrar() { return cola.toString(); }
}

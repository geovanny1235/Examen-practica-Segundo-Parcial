package servicios;

import modelo.Estudiante;

/** Fachada que une todos los módulos para que compartan datos como una sola aplicación. */
public class SigacSistema {

    public static final String UNIVERSIDAD = "Universidad Técnica de Ambato";
    public static final String FACULTAD = "FISEI";
    public static final String CARRERA = "Ingeniería en Software";

    public final GestionEstudiantes estudiantes;
    public final RedLaboratorios laboratorios;
    public final RedSocial social;
    public final ServicioSolicitudes solicitudes;

    public SigacSistema() {
        estudiantes = new GestionEstudiantes(new OrganizacionAcademica(UNIVERSIDAD));
        laboratorios = new RedLaboratorios();
        social = new RedSocial();
        solicitudes = new ServicioSolicitudes(estudiantes, laboratorios);
    }

    /**
     * Carga el caso integrador de la guía.
     * Orden de inserción de matrículas: 50, 30, 70, 20, 40, 60, 80.
     * Aristas de laboratorio (dirigidas, en este orden): PC1→SW1, SW1→SRV1, SRV1→PC2, PC1→PC3. PC4 aislado.
     * Amistades (no dirigidas): Ana-Beto, Ana-Carla, Beto-Diego, Carla-Diego, Carla-Elena.
     */
    public void cargarCasoIntegrador() {
        int[] matriculas = {50, 30, 70, 20, 40, 60, 80};
        for (int m : matriculas)
            estudiantes.cargarInicial(new Estudiante(m, "Estudiante " + m, FACULTAD, CARRERA));

        String[] equipos = {"PC1", "SW1", "SRV1", "PC2", "PC3", "PC4"};
        for (String eq : equipos) laboratorios.agregarEquipo(eq);
        laboratorios.conectar("PC1", "SW1", 1);
        laboratorios.conectar("SW1", "SRV1", 2);
        laboratorios.conectar("SRV1", "PC2", 1);
        laboratorios.conectar("PC1", "PC3", 3);

        String[] usuarios = {"Ana", "Beto", "Carla", "Diego", "Elena"};
        for (String u : usuarios) social.agregarUsuario(u);
        social.agregarAmistad("Ana", "Beto");
        social.agregarAmistad("Ana", "Carla");
        social.agregarAmistad("Beto", "Diego");
        social.agregarAmistad("Carla", "Diego");
        social.agregarAmistad("Carla", "Elena");
    }
}

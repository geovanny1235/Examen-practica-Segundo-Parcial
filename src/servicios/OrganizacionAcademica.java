package servicios;

import estructuras.ArbolGeneral;
import modelo.Estudiante;

/** Jerarquía Universidad → Facultad → Carrera → Estudiantes (árbol general). */
public class OrganizacionAcademica {

    private final ArbolGeneral arbol;

    public OrganizacionAcademica(String universidad) { arbol = new ArbolGeneral(universidad); }

    public void agregarEstudiante(Estudiante e) {
        if (e == null) throw new IllegalArgumentException("El estudiante no puede ser nulo.");
        String raiz = arbol.getRaiz().getEtiqueta();
        if (arbol.buscar(e.getFacultad()) == null) arbol.agregarHijo(raiz, e.getFacultad());
        if (arbol.buscar(e.getCarrera()) == null) arbol.agregarHijo(e.getFacultad(), e.getCarrera());
        arbol.agregarHijo(e.getCarrera(), e.etiqueta());
    }

    public boolean quitarEstudiante(Estudiante e) {
        if (e == null) throw new IllegalArgumentException("El estudiante no puede ser nulo.");
        return arbol.eliminar(e.etiqueta());
    }

    public boolean contiene(Estudiante e) { return e != null && arbol.buscar(e.etiqueta()) != null; }

    public ArbolGeneral getArbol() { return arbol; }
    public String mostrar() { return arbol.imprimir(); }
}

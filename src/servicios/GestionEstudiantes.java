package servicios;

import estructuras.ABB;
import estructuras.ListaEnlazada;
import estructuras.Pila;
import estructuras.VectorDinamico;
import modelo.Estudiante;
import modelo.Operacion;

/**
 * M1 + M2 (historial) + M3 (ABB y árbol académico).
 * Mantiene sincronizadas cuatro estructuras: vector, lista enlazada, ABB (índice) y árbol general.
 * Toda alta/baja pasa por aquí para que los módulos compartan los mismos datos.
 */
public class GestionEstudiantes {

    private final VectorDinamico<Estudiante> vector = new VectorDinamico<>();
    private final ListaEnlazada<Estudiante> lista = new ListaEnlazada<>();
    private final ABB<Estudiante> indice = new ABB<>();
    private final Pila<Operacion> historial = new Pila<>();
    private final OrganizacionAcademica organizacion;

    public GestionEstudiantes(OrganizacionAcademica organizacion) {
        if (organizacion == null) throw new IllegalArgumentException("La organización académica no puede ser nula.");
        this.organizacion = organizacion;
    }

    // ---------- CRUD ----------

    /** Registra y guarda la operación en el historial (reversible). */
    public void registrar(Estudiante e) {
        agregar(e);
        historial.apilar(new Operacion(Operacion.Tipo.REGISTRO, e));
    }

    /** Carga inicial de datos: no deja rastro en el historial. */
    public void cargarInicial(Estudiante e) { agregar(e); }

    /** Elimina de las cuatro estructuras y guarda la operación en el historial. */
    public Estudiante eliminar(int matricula) {
        Estudiante e = quitar(matricula);
        historial.apilar(new Operacion(Operacion.Tipo.ELIMINACION, e));
        return e;
    }

    public boolean existe(int matricula) { return indice.contiene(matricula); }

    // ---------- Búsquedas (devuelven null si no existe) ----------

    public Estudiante buscarEnVector(int matricula) {
        ultimasComparacionesVector = 0;
        for (int i = 0; i < vector.tamano(); i++) {
            ultimasComparacionesVector++;
            if (vector.obtener(i).getMatricula() == matricula) return vector.obtener(i);
        }
        return null;
    }

    public Estudiante buscarEnLista(int matricula) {
        ultimasComparacionesLista = 0;
        for (Estudiante e : lista) {
            ultimasComparacionesLista++;
            if (e.getMatricula() == matricula) return e;
        }
        return null;
    }

    public Estudiante buscarEnABB(int matricula) { return indice.buscar(matricula); }

    private int ultimasComparacionesVector;
    private int ultimasComparacionesLista;

    public int comparacionesVector() { return ultimasComparacionesVector; }
    public int comparacionesLista() { return ultimasComparacionesLista; }
    public int comparacionesABB() { return indice.getUltimasComparaciones(); }

    // ---------- Historial LIFO ----------

    /** Revierte la última operación reversible. Devuelve una descripción de lo que deshizo. */
    public String deshacer() {
        if (historial.estaVacia()) throw new IllegalStateException("No hay operaciones para deshacer.");
        Operacion op = historial.tope();
        if (op.getTipo() == Operacion.Tipo.REGISTRO) quitar(op.getEstudiante().getMatricula());
        else agregar(op.getEstudiante());
        historial.desapilar(); // solo se saca si la reversión tuvo éxito
        return "Deshecho: " + op;
    }

    public int operacionesEnHistorial() { return historial.tamano(); }
    public String mostrarHistorial() { return historial.toString(); }

    // ---------- Consultas ----------

    public int tamano() { return vector.tamano(); }
    public ListaEnlazada<Integer> inorden() { return indice.inorden(); }
    public ListaEnlazada<Integer> preorden() { return indice.preorden(); }
    public ListaEnlazada<Integer> posorden() { return indice.posorden(); }
    public int alturaABB() { return indice.altura(); }
    public OrganizacionAcademica getOrganizacion() { return organizacion; }

    /** Copia de los estudiantes en orden de registro (para mostrarlos en tablas). */
    public VectorDinamico<Estudiante> copiaEstudiantes() {
        VectorDinamico<Estudiante> copia = new VectorDinamico<>();
        for (int i = 0; i < vector.tamano(); i++) copia.agregar(vector.obtener(i));
        return copia;
    }

    // ---------- Internos (mantienen las estructuras sincronizadas) ----------

    private void agregar(Estudiante e) {
        if (e == null) throw new IllegalArgumentException("El estudiante no puede ser nulo.");
        if (indice.contiene(e.getMatricula()))
            throw new IllegalArgumentException("Ya existe un estudiante con la matrícula " + e.getMatricula() + ".");
        vector.agregar(e);
        lista.agregarFinal(e);
        indice.insertar(e.getMatricula(), e);
        organizacion.agregarEstudiante(e);
    }

    private Estudiante quitar(int matricula) {
        Estudiante e = buscarEnABB(matricula);
        if (e == null) throw new IllegalArgumentException("No existe un estudiante con la matrícula " + matricula + ".");
        for (int i = 0; i < vector.tamano(); i++) {
            if (vector.obtener(i).getMatricula() == matricula) { vector.eliminarEn(i); break; }
        }
        lista.eliminar(e);
        indice.eliminar(matricula);
        organizacion.quitarEstudiante(e);
        return e;
    }
}

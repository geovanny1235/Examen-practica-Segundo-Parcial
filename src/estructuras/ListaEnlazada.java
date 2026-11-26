package estructuras;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.function.Predicate;

/**
 * Lista enlazada simple con puntero a la cola.
 * agregarFinal O(1), agregarInicio O(1), obtener O(n), eliminar O(n).
 */
public class ListaEnlazada<T> implements Iterable<T> {

    private static class Nodo<T> {
        T dato;
        Nodo<T> siguiente;
        Nodo(T dato) { this.dato = dato; }
    }

    private Nodo<T> cabeza;
    private Nodo<T> cola;
    private int tamano;

    public void agregarFinal(T dato) {
        if (dato == null) throw new IllegalArgumentException("No se permiten elementos nulos.");
        Nodo<T> nuevo = new Nodo<>(dato);
        if (cabeza == null) { cabeza = cola = nuevo; }
        else { cola.siguiente = nuevo; cola = nuevo; }
        tamano++;
    }

    public void agregarInicio(T dato) {
        if (dato == null) throw new IllegalArgumentException("No se permiten elementos nulos.");
        Nodo<T> nuevo = new Nodo<>(dato);
        nuevo.siguiente = cabeza;
        cabeza = nuevo;
        if (cola == null) cola = nuevo;
        tamano++;
    }

    public T obtener(int indice) {
        if (indice < 0 || indice >= tamano)
            throw new IndexOutOfBoundsException("Índice fuera de rango: " + indice);
        Nodo<T> actual = cabeza;
        for (int i = 0; i < indice; i++) actual = actual.siguiente;
        return actual.dato;
    }

    /** Elimina todos los elementos que cumplan la condición. Devuelve cuántos eliminó. */
    public int eliminarSi(Predicate<T> condicion) {
        int eliminados = 0;
        Nodo<T> anterior = null;
        Nodo<T> actual = cabeza;
        while (actual != null) {
            if (condicion.test(actual.dato)) {
                if (anterior == null) cabeza = actual.siguiente;
                else anterior.siguiente = actual.siguiente;
                if (actual == cola) cola = anterior;
                tamano--;
                eliminados++;
            } else {
                anterior = actual;
            }
            actual = actual.siguiente;
        }
        return eliminados;
    }

    /** Elimina la primera aparición (por equals). */
    public boolean eliminar(T dato) {
        boolean[] yaEliminado = {false};
        return eliminarSi(x -> {
            if (!yaEliminado[0] && x.equals(dato)) { yaEliminado[0] = true; return true; }
            return false;
        }) > 0;
    }

    public int tamano() { return tamano; }
    public boolean estaVacia() { return tamano == 0; }

    @Override
    public Iterator<T> iterator() {
        return new Iterator<T>() {
            private Nodo<T> actual = cabeza;
            public boolean hasNext() { return actual != null; }
            public T next() {
                if (actual == null) throw new NoSuchElementException();
                T d = actual.dato;
                actual = actual.siguiente;
                return d;
            }
        };
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        for (T x : this) {
            if (sb.length() > 1) sb.append(", ");
            sb.append(x);
        }
        return sb.append("]").toString();
    }
}

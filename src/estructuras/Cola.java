package estructuras;

/** Cola FIFO con nodos enlazados. encolar, desencolar y frente son O(1). */
public class Cola<T> {

    private static class Nodo<T> {
        T dato;
        Nodo<T> siguiente;
        Nodo(T dato) { this.dato = dato; }
    }

    private Nodo<T> frente;
    private Nodo<T> fin;
    private int tamano;

    public void encolar(T dato) {
        if (dato == null) throw new IllegalArgumentException("No se permiten elementos nulos.");
        Nodo<T> nuevo = new Nodo<>(dato);
        if (fin == null) { frente = fin = nuevo; }
        else { fin.siguiente = nuevo; fin = nuevo; }
        tamano++;
    }

    public T desencolar() {
        if (frente == null) throw new IllegalStateException("La cola está vacía.");
        T dato = frente.dato;
        frente = frente.siguiente;
        if (frente == null) fin = null;
        tamano--;
        return dato;
    }

    public T frente() {
        if (frente == null) throw new IllegalStateException("La cola está vacía.");
        return frente.dato;
    }

    public boolean estaVacia() { return frente == null; }
    public int tamano() { return tamano; }

    @Override
    public String toString() {
        if (frente == null) return "[]";
        StringBuilder sb = new StringBuilder("[frente: ");
        for (Nodo<T> n = frente; n != null; n = n.siguiente) {
            if (n != frente) sb.append(", ");
            sb.append(n.dato);
        }
        return sb.append("]").toString();
    }
}

package estructuras;

/** Pila LIFO con nodos enlazados. apilar, desapilar y tope son O(1). */
public class Pila<T> {

    private static class Nodo<T> {
        T dato;
        Nodo<T> abajo;
        Nodo(T dato, Nodo<T> abajo) { this.dato = dato; this.abajo = abajo; }
    }

    private Nodo<T> cima;
    private int tamano;

    public void apilar(T dato) {
        if (dato == null) throw new IllegalArgumentException("No se permiten elementos nulos.");
        cima = new Nodo<>(dato, cima);
        tamano++;
    }

    public T desapilar() {
        if (cima == null) throw new IllegalStateException("La pila está vacía.");
        T dato = cima.dato;
        cima = cima.abajo;
        tamano--;
        return dato;
    }

    public T tope() {
        if (cima == null) throw new IllegalStateException("La pila está vacía.");
        return cima.dato;
    }

    public boolean estaVacia() { return cima == null; }
    public int tamano() { return tamano; }

    @Override
    public String toString() {
        if (cima == null) return "[]";
        StringBuilder sb = new StringBuilder("[tope: ");
        for (Nodo<T> n = cima; n != null; n = n.abajo) {
            if (n != cima) sb.append(", ");
            sb.append(n.dato);
        }
        return sb.append("]").toString();
    }
}

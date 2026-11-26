package estructuras;

/**
 * Árbol binario de búsqueda con clave entera (matrícula).
 *
 * Política de eliminación (para que las pruebas sean reproducibles):
 *  - Sin hijos: se quita el nodo.
 *  - Un hijo: el hijo ocupa su lugar.
 *  - Dos hijos: se reemplaza por su SUCESOR INORDEN (mínimo del subárbol derecho).
 *
 * Complejidad: insertar/buscar/eliminar O(h); h = log n promedio, n en el peor caso (árbol degenerado).
 */
public class ABB<V> {

    private class Nodo {
        int clave;
        V valor;
        Nodo izq, der;
        Nodo(int clave, V valor) { this.clave = clave; this.valor = valor; }
    }

    private Nodo raiz;
    private int tamano;
    private int ultimasComparaciones;

    /** @return false si la clave ya existe (no se inserta). */
    public boolean insertar(int clave, V valor) {
        if (valor == null) throw new IllegalArgumentException("El valor no puede ser nulo.");
        if (raiz == null) { raiz = new Nodo(clave, valor); tamano++; return true; }
        Nodo actual = raiz;
        while (true) {
            if (clave == actual.clave) return false;
            if (clave < actual.clave) {
                if (actual.izq == null) { actual.izq = new Nodo(clave, valor); break; }
                actual = actual.izq;
            } else {
                if (actual.der == null) { actual.der = new Nodo(clave, valor); break; }
                actual = actual.der;
            }
        }
        tamano++;
        return true;
    }

    /** Busca contando comparaciones (ver getUltimasComparaciones). */
    public V buscar(int clave) {
        ultimasComparaciones = 0;
        Nodo actual = raiz;
        while (actual != null) {
            ultimasComparaciones++;
            if (clave == actual.clave) return actual.valor;
            actual = clave < actual.clave ? actual.izq : actual.der;
        }
        return null;
    }

    public boolean contiene(int clave) {
        Nodo actual = raiz;
        while (actual != null) {
            if (clave == actual.clave) return true;
            actual = clave < actual.clave ? actual.izq : actual.der;
        }
        return false;
    }

    public boolean eliminar(int clave) {
        if (!contiene(clave)) return false;
        raiz = eliminar(raiz, clave);
        tamano--;
        return true;
    }

    private Nodo eliminar(Nodo n, int clave) {
        if (n == null) return null;
        if (clave < n.clave) n.izq = eliminar(n.izq, clave);
        else if (clave > n.clave) n.der = eliminar(n.der, clave);
        else {
            if (n.izq == null) return n.der;
            if (n.der == null) return n.izq;
            Nodo sucesor = n.der;
            while (sucesor.izq != null) sucesor = sucesor.izq;
            n.clave = sucesor.clave;
            n.valor = sucesor.valor;
            n.der = eliminar(n.der, sucesor.clave);
        }
        return n;
    }

    public ListaEnlazada<Integer> inorden() {
        ListaEnlazada<Integer> r = new ListaEnlazada<>();
        inorden(raiz, r);
        return r;
    }
    private void inorden(Nodo n, ListaEnlazada<Integer> r) {
        if (n == null) return;
        inorden(n.izq, r); r.agregarFinal(n.clave); inorden(n.der, r);
    }

    public ListaEnlazada<Integer> preorden() {
        ListaEnlazada<Integer> r = new ListaEnlazada<>();
        preorden(raiz, r);
        return r;
    }
    private void preorden(Nodo n, ListaEnlazada<Integer> r) {
        if (n == null) return;
        r.agregarFinal(n.clave); preorden(n.izq, r); preorden(n.der, r);
    }

    public ListaEnlazada<Integer> posorden() {
        ListaEnlazada<Integer> r = new ListaEnlazada<>();
        posorden(raiz, r);
        return r;
    }
    private void posorden(Nodo n, ListaEnlazada<Integer> r) {
        if (n == null) return;
        posorden(n.izq, r); posorden(n.der, r); r.agregarFinal(n.clave);
    }

    public int altura() { return altura(raiz); }
    private int altura(Nodo n) {
        return n == null ? 0 : 1 + Math.max(altura(n.izq), altura(n.der));
    }

    public int tamano() { return tamano; }
    public boolean estaVacio() { return tamano == 0; }
    public int getUltimasComparaciones() { return ultimasComparaciones; }
}

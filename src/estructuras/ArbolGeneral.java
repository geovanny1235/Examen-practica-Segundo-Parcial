package estructuras;

/**
 * Árbol general (n-ario). Cada nodo guarda sus hijos en una lista enlazada.
 * Las etiquetas son únicas en todo el árbol.
 * buscar O(n), agregarHijo O(n) por la búsqueda del padre, recorridos O(n).
 */
public class ArbolGeneral {

    public static class Nodo {
        private final String etiqueta;
        private final ListaEnlazada<Nodo> hijos = new ListaEnlazada<>();
        private Nodo(String etiqueta) { this.etiqueta = etiqueta; }
        public String getEtiqueta() { return etiqueta; }
        public ListaEnlazada<Nodo> getHijos() { return hijos; }
    }

    private final Nodo raiz;
    private int tamano = 1;

    public ArbolGeneral(String etiquetaRaiz) {
        validar(etiquetaRaiz);
        raiz = new Nodo(etiquetaRaiz);
    }

    public Nodo getRaiz() { return raiz; }

    public void agregarHijo(String etiquetaPadre, String etiquetaHijo) {
        validar(etiquetaPadre);
        validar(etiquetaHijo);
        Nodo padre = buscar(etiquetaPadre);
        if (padre == null) throw new IllegalArgumentException("El nodo padre no existe: " + etiquetaPadre);
        if (buscar(etiquetaHijo) != null) throw new IllegalArgumentException("Ya existe el nodo: " + etiquetaHijo);
        padre.hijos.agregarFinal(new Nodo(etiquetaHijo));
        tamano++;
    }

    public Nodo buscar(String etiqueta) { return buscar(raiz, etiqueta); }

    private Nodo buscar(Nodo n, String etiqueta) {
        if (n.etiqueta.equals(etiqueta)) return n;
        for (Nodo h : n.hijos) {
            Nodo r = buscar(h, etiqueta);
            if (r != null) return r;
        }
        return null;
    }

    /** Elimina el nodo y todo su subárbol. La raíz no se puede eliminar. */
    public boolean eliminar(String etiqueta) {
        validar(etiqueta);
        if (raiz.etiqueta.equals(etiqueta)) throw new IllegalArgumentException("No se puede eliminar la raíz.");
        Nodo padre = buscarPadre(raiz, etiqueta);
        if (padre == null) return false;
        Nodo objetivo = null;
        for (Nodo h : padre.hijos) if (h.etiqueta.equals(etiqueta)) objetivo = h;
        tamano -= contar(objetivo);
        padre.hijos.eliminarSi(h -> h.etiqueta.equals(etiqueta));
        return true;
    }

    private Nodo buscarPadre(Nodo n, String etiqueta) {
        for (Nodo h : n.hijos) {
            if (h.etiqueta.equals(etiqueta)) return n;
            Nodo r = buscarPadre(h, etiqueta);
            if (r != null) return r;
        }
        return null;
    }

    private int contar(Nodo n) {
        int c = 1;
        for (Nodo h : n.hijos) c += contar(h);
        return c;
    }

    public ListaEnlazada<String> preorden() {
        ListaEnlazada<String> r = new ListaEnlazada<>();
        preorden(raiz, r);
        return r;
    }
    private void preorden(Nodo n, ListaEnlazada<String> r) {
        r.agregarFinal(n.etiqueta);
        for (Nodo h : n.hijos) preorden(h, r);
    }

    /** Altura en aristas: la raíz sola tiene altura 0. */
    public int altura() { return altura(raiz); }
    private int altura(Nodo n) {
        int max = 0;
        for (Nodo h : n.hijos) max = Math.max(max, 1 + altura(h));
        return max;
    }

    public int tamano() { return tamano; }

    public String imprimir() {
        StringBuilder sb = new StringBuilder();
        imprimir(raiz, 0, sb);
        return sb.toString();
    }
    private void imprimir(Nodo n, int nivel, StringBuilder sb) {
        sb.append("  ".repeat(nivel)).append(n.etiqueta).append("\n");
        for (Nodo h : n.hijos) imprimir(h, nivel + 1, sb);
    }

    private void validar(String s) {
        if (s == null || s.isBlank()) throw new IllegalArgumentException("La etiqueta no puede ser nula ni vacía.");
    }
}

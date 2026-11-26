package estructuras;

/**
 * Grafo dinámico con listas de adyacencia ponderadas (dirigido o no dirigido).
 *
 * Orden de inserción de vecinos: cada arista nueva se agrega AL FINAL de la lista de adyacencia,
 * y BFS/DFS visitan los vecinos en ese orden (así los resultados son reproducibles).
 *
 * Complejidades: BFS/DFS O(V + E); agregarArista O(grado) (revisa duplicados);
 * eliminarArista O(grado); eliminarVertice O(V + E).
 */
public class Grafo {

    private static class Arista {
        final Vertice destino;
        final int peso;
        Arista(Vertice destino, int peso) { this.destino = destino; this.peso = peso; }
    }

    private static class Vertice {
        final String nombre;
        final ListaEnlazada<Arista> adyacentes = new ListaEnlazada<>();
        boolean visitado;
        Vertice(String nombre) { this.nombre = nombre; }
    }

    private final boolean dirigido;
    private final ListaEnlazada<Vertice> vertices = new ListaEnlazada<>();

    public Grafo(boolean dirigido) { this.dirigido = dirigido; }

    public void agregarVertice(String nombre) {
        validar(nombre);
        if (buscar(nombre) != null) throw new IllegalArgumentException("El vértice ya existe: " + nombre);
        vertices.agregarFinal(new Vertice(nombre));
    }

    public void agregarArista(String origen, String destino, int peso) {
        Vertice o = obtener(origen);
        Vertice d = obtener(destino);
        if (o == d) throw new IllegalArgumentException("No se permiten lazos (arista de un vértice a sí mismo).");
        if (peso <= 0) throw new IllegalArgumentException("El peso debe ser positivo.");
        if (existe(o, d)) throw new IllegalArgumentException("La arista ya existe: " + origen + " → " + destino);
        o.adyacentes.agregarFinal(new Arista(d, peso));
        if (!dirigido) d.adyacentes.agregarFinal(new Arista(o, peso));
    }

    /** @return true si existía y se eliminó (en no dirigidos se quita en ambos sentidos). */
    public boolean eliminarArista(String origen, String destino) {
        Vertice o = obtener(origen);
        Vertice d = obtener(destino);
        boolean eliminada = o.adyacentes.eliminarSi(a -> a.destino == d) > 0;
        if (!dirigido) d.adyacentes.eliminarSi(a -> a.destino == o);
        return eliminada;
    }

    /** Elimina el vértice y TODAS las aristas entrantes y salientes. */
    public void eliminarVertice(String nombre) {
        Vertice v = obtener(nombre);
        for (Vertice otro : vertices) otro.adyacentes.eliminarSi(a -> a.destino == v);
        vertices.eliminarSi(x -> x == v);
    }

    public boolean existeVertice(String nombre) { return nombre != null && buscar(nombre) != null; }

    public boolean existeArista(String origen, String destino) {
        return existe(obtener(origen), obtener(destino));
    }

    public ListaEnlazada<String> vecinos(String nombre) {
        ListaEnlazada<String> r = new ListaEnlazada<>();
        for (Arista a : obtener(nombre).adyacentes) r.agregarFinal(a.destino.nombre);
        return r;
    }

    /** Recorrido en anchura usando una Cola. */
    public ListaEnlazada<String> bfs(String origen) {
        Vertice inicio = obtener(origen);
        limpiarMarcas();
        ListaEnlazada<String> orden = new ListaEnlazada<>();
        Cola<Vertice> cola = new Cola<>();
        inicio.visitado = true;
        cola.encolar(inicio);
        while (!cola.estaVacia()) {
            Vertice actual = cola.desencolar();
            orden.agregarFinal(actual.nombre);
            for (Arista a : actual.adyacentes) {
                if (!a.destino.visitado) {
                    a.destino.visitado = true;
                    cola.encolar(a.destino);
                }
            }
        }
        return orden;
    }

    /** Recorrido en profundidad (recursivo). */
    public ListaEnlazada<String> dfs(String origen) {
        Vertice inicio = obtener(origen);
        limpiarMarcas();
        ListaEnlazada<String> orden = new ListaEnlazada<>();
        dfs(inicio, orden);
        return orden;
    }

    private void dfs(Vertice v, ListaEnlazada<String> orden) {
        v.visitado = true;
        orden.agregarFinal(v.nombre);
        for (Arista a : v.adyacentes) if (!a.destino.visitado) dfs(a.destino, orden);
    }

    /** Vértices que NO se alcanzan desde el origen (en el orden en que se crearon). */
    public ListaEnlazada<String> noAlcanzables(String origen) {
        bfs(origen); // deja marcados los alcanzables
        ListaEnlazada<String> r = new ListaEnlazada<>();
        for (Vertice v : vertices) if (!v.visitado) r.agregarFinal(v.nombre);
        return r;
    }

    public boolean hayCamino(String origen, String destino) {
        obtener(destino);
        ListaEnlazada<String> alcanzados = bfs(origen);
        for (String s : alcanzados) if (s.equals(destino)) return true;
        return false;
    }

    public int numVertices() { return vertices.tamano(); }

    public int numAristas() {
        int total = 0;
        for (Vertice v : vertices) total += v.adyacentes.tamano();
        return dirigido ? total : total / 2;
    }

    public ListaEnlazada<String> nombresVertices() {
        ListaEnlazada<String> r = new ListaEnlazada<>();
        for (Vertice v : vertices) r.agregarFinal(v.nombre);
        return r;
    }

    /** Lista de adyacencia legible: vértice: vecino(peso), ... */
    public String mostrar() {
        StringBuilder sb = new StringBuilder();
        for (Vertice v : vertices) {
            sb.append(v.nombre).append(": ");
            if (v.adyacentes.estaVacia()) sb.append("(sin conexiones)");
            boolean primero = true;
            for (Arista a : v.adyacentes) {
                if (!primero) sb.append(", ");
                sb.append(a.destino.nombre).append("(").append(a.peso).append(")");
                primero = false;
            }
            sb.append("\n");
        }
        return sb.toString();
    }

    // ---------- auxiliares ----------

    private boolean existe(Vertice o, Vertice d) {
        for (Arista a : o.adyacentes) if (a.destino == d) return true;
        return false;
    }

    private Vertice buscar(String nombre) {
        for (Vertice v : vertices) if (v.nombre.equals(nombre)) return v;
        return null;
    }

    private Vertice obtener(String nombre) {
        validar(nombre);
        Vertice v = buscar(nombre);
        if (v == null) throw new IllegalArgumentException("El vértice no existe: " + nombre);
        return v;
    }

    private void limpiarMarcas() { for (Vertice v : vertices) v.visitado = false; }

    private void validar(String nombre) {
        if (nombre == null || nombre.isBlank())
            throw new IllegalArgumentException("El nombre del vértice no puede ser nulo ni vacío.");
    }
}

package servicios;

import estructuras.Grafo;
import estructuras.ListaEnlazada;

/**
 * M4: red de equipos de laboratorio como grafo DIRIGIDO y ponderado (peso = latencia en ms).
 * "PC1 → SW1" significa que PC1 puede enviar a SW1, pero no necesariamente al revés.
 */
public class RedLaboratorios {

    private final Grafo grafo = new Grafo(true);

    public void agregarEquipo(String nombre) { grafo.agregarVertice(nombre); }
    public void conectar(String origen, String destino, int peso) { grafo.agregarArista(origen, destino, peso); }
    public boolean desconectar(String origen, String destino) { return grafo.eliminarArista(origen, destino); }
    public void retirarEquipo(String nombre) { grafo.eliminarVertice(nombre); }
    public boolean existeEquipo(String nombre) { return grafo.existeVertice(nombre); }
    public ListaEnlazada<String> bfs(String origen) { return grafo.bfs(origen); }
    public ListaEnlazada<String> dfs(String origen) { return grafo.dfs(origen); }
    public ListaEnlazada<String> noAlcanzables(String origen) { return grafo.noAlcanzables(origen); }
    public boolean hayCamino(String origen, String destino) { return grafo.hayCamino(origen, destino); }
    public ListaEnlazada<String> equipos() { return grafo.nombresVertices(); }
    public int numEquipos() { return grafo.numVertices(); }
    public int numConexiones() { return grafo.numAristas(); }
    public String mostrar() { return grafo.mostrar(); }
}

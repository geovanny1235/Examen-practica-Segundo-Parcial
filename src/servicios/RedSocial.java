package servicios;

import estructuras.Grafo;
import estructuras.ListaEnlazada;
import estructuras.VectorDinamico;
import modelo.Recomendacion;

/**
 * M5: red social como grafo NO dirigido (la amistad es simétrica).
 *
 * Recomendación de segundo grado: para cada amigo directo de U, se recorren sus amigos C;
 * si C no es U ni amigo directo de U, se suma un amigo en común a C.
 * Resultado ordenado por amigos en común (descendente) y, en empate, por nombre.
 * Complejidad: O(sum(grado(amigo)) · k) con k = candidatos distintos (búsqueda lineal del candidato).
 */
public class RedSocial {

    private final Grafo grafo = new Grafo(false);

    public void agregarUsuario(String nombre) { grafo.agregarVertice(nombre); }
    public void agregarAmistad(String a, String b) { grafo.agregarArista(a, b, 1); }
    public boolean eliminarAmistad(String a, String b) { return grafo.eliminarArista(a, b); }
    public ListaEnlazada<String> amigos(String usuario) { return grafo.vecinos(usuario); }
    public ListaEnlazada<String> usuarios() { return grafo.nombresVertices(); }
    public String mostrar() { return grafo.mostrar(); }

    public VectorDinamico<Recomendacion> recomendar(String usuario) {
        ListaEnlazada<String> directos = grafo.vecinos(usuario); // lanza error si el usuario no existe
        ListaEnlazada<Recomendacion> candidatos = new ListaEnlazada<>();

        for (String amigo : directos) {
            for (String posible : grafo.vecinos(amigo)) {
                if (posible.equals(usuario) || grafo.existeArista(usuario, posible)) continue;
                Recomendacion existente = null;
                for (Recomendacion r : candidatos) if (r.getContacto().equals(posible)) existente = r;
                if (existente == null) candidatos.agregarFinal(new Recomendacion(posible));
                else existente.sumarAmigoEnComun();
            }
        }

        VectorDinamico<Recomendacion> ordenado = new VectorDinamico<>();
        for (Recomendacion r : candidatos) ordenado.agregar(r);
        ordenarPorAmigosEnComun(ordenado);
        return ordenado;
    }

    /** Ordenamiento por inserción: más amigos en común primero; empate por nombre. */
    private void ordenarPorAmigosEnComun(VectorDinamico<Recomendacion> v) {
        for (int i = 1; i < v.tamano(); i++) {
            Recomendacion clave = v.obtener(i);
            int j = i - 1;
            while (j >= 0 && vaDespues(v.obtener(j), clave)) {
                v.establecer(j + 1, v.obtener(j));
                j--;
            }
            v.establecer(j + 1, clave);
        }
    }

    private boolean vaDespues(Recomendacion a, Recomendacion b) {
        if (a.getAmigosEnComun() != b.getAmigosEnComun()) return a.getAmigosEnComun() < b.getAmigosEnComun();
        return a.getContacto().compareTo(b.getContacto()) > 0;
    }
}

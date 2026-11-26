package pruebas;

import estructuras.ABB;
import estructuras.Cola;
import estructuras.Grafo;
import estructuras.ListaEnlazada;
import estructuras.Pila;
import estructuras.VectorDinamico;
import modelo.Estudiante;
import modelo.Recomendacion;
import servicios.SigacSistema;

/**
 * Pruebas sin dependencias externas (no usa JUnit).
 * Ejecución: java -cp out pruebas.PruebasSIGAC [--md]   (--md imprime la matriz en Markdown)
 */
public class PruebasSIGAC {

    private static final StringBuilder md = new StringBuilder();
    private static int total = 0, fallidas = 0;
    private static boolean modoMarkdown;

    public static void main(String[] args) {
        modoMarkdown = args.length > 0 && args[0].equals("--md");
        if (modoMarkdown) {
            md.append("| ID | Tipo | Prueba | Resultado esperado | Estado |\n|---|---|---|---|---|\n");
        }

        normales();
        extremas();
        erroneas();

        String resumen = "\nTotal: " + total + " | Aprobadas: " + (total - fallidas) + " | Fallidas: " + fallidas;
        if (modoMarkdown) { System.out.print(md); System.out.println(resumen.replace("\n", "\n\n")); }
        else System.out.println(resumen);
        System.exit(fallidas == 0 ? 0 : 1);
    }

    // =====================================================================
    // NORMALES (caso integrador de la guía)
    // =====================================================================
    private static void normales() {
        SigacSistema s = nuevoSistema();

        igual("N01", "normal", "Inorden del ABB con las 7 matrículas",
              "[20, 30, 40, 50, 60, 70, 80]", s.estudiantes.inorden().toString());
        igual("N02", "normal", "Preorden del ABB",
              "[50, 30, 20, 40, 70, 60, 80]", s.estudiantes.preorden().toString());
        igual("N03", "normal", "Posorden del ABB",
              "[20, 40, 30, 60, 80, 70, 50]", s.estudiantes.posorden().toString());

        s.estudiantes.eliminar(30);
        igual("N04", "normal", "Eliminar 30 (dos hijos) conserva el inorden ordenado",
              "[20, 40, 50, 60, 70, 80]", s.estudiantes.inorden().toString());
        igual("N05", "normal", "Preorden tras eliminar 30 (sucesor inorden = 40 ocupa su lugar)",
              "[50, 40, 20, 70, 60, 80]", s.estudiantes.preorden().toString());
        verdad("N06", "normal", "Eliminar 30 lo quita de vector, lista, ABB y árbol académico",
               s.estudiantes.buscarEnVector(30) == null && s.estudiantes.buscarEnLista(30) == null
               && s.estudiantes.buscarEnABB(30) == null
               && !s.estudiantes.getOrganizacion().getArbol().preorden().toString().contains("30 - "));

        // M2 FIFO: tres solicitudes
        s.solicitudes.registrar(50, "PC1", "Práctica de redes");
        s.solicitudes.registrar(70, "PC2", "Compilar proyecto");
        s.solicitudes.registrar(20, "PC3", "Examen");
        igual("N07", "normal", "Cola FIFO: la primera atendida es la solicitud #1", "1", "" + s.solicitudes.atender().getId());
        igual("N08", "normal", "Cola FIFO: la segunda atendida es la solicitud #2", "2", "" + s.solicitudes.atender().getId());
        igual("N09", "normal", "Cola FIFO: la tercera atendida es la solicitud #3", "3", "" + s.solicitudes.atender().getId());

        // M2 LIFO: dos operaciones reversibles (historial ya tiene ELIMINACION 30)
        s.estudiantes.registrar(new Estudiante(90, "Estudiante 90", SigacSistema.FACULTAD, SigacSistema.CARRERA));
        s.estudiantes.deshacer(); // deshace REGISTRO 90
        verdad("N10", "normal", "Deshacer (1.ª): se revierte el último registro (90)", !s.estudiantes.existe(90));
        s.estudiantes.deshacer(); // deshace ELIMINACION 30
        verdad("N11", "normal", "Deshacer (2.ª): vuelve la matrícula 30 eliminada", s.estudiantes.existe(30));
        igual("N12", "normal", "Tras recuperar 30 el inorden vuelve a tener las 7 matrículas",
              "[20, 30, 40, 50, 60, 70, 80]", s.estudiantes.inorden().toString());

        // M4 BFS / DFS / no alcanzables
        igual("N13", "normal", "BFS desde PC1", "[PC1, SW1, PC3, SRV1, PC2]", s.laboratorios.bfs("PC1").toString());
        igual("N14", "normal", "DFS desde PC1", "[PC1, SW1, SRV1, PC2, PC3]", s.laboratorios.dfs("PC1").toString());
        igual("N15", "normal", "PC4 no es alcanzable desde PC1", "[PC4]", s.laboratorios.noAlcanzables("PC1").toString());

        // M5 recomendaciones
        VectorDinamico<Recomendacion> rec = s.social.recomendar("Ana");
        igual("N16", "normal", "Recomendaciones para Ana: Diego (2) y luego Elena (1)",
              "[Diego (2 amigos en común), Elena (1 amigo en común)]", rec.toString());

        // M4 eliminar arista y actualizar conectividad
        s.laboratorios.desconectar("PC1", "SW1");
        igual("N17", "normal", "Tras eliminar PC1→SW1, BFS desde PC1", "[PC1, PC3]", s.laboratorios.bfs("PC1").toString());
        igual("N18", "normal", "Tras eliminar PC1→SW1, no alcanzables desde PC1",
              "[SW1, SRV1, PC2, PC4]", s.laboratorios.noAlcanzables("PC1").toString());

        // M3 árbol general
        SigacSistema t = nuevoSistema();
        igual("N19", "normal", "Árbol académico: 1 universidad + 1 facultad + 1 carrera + 7 estudiantes",
              "10", "" + t.estudiantes.getOrganizacion().getArbol().tamano());
        igual("N20", "normal", "Altura del árbol académico (aristas)", "3", "" + t.estudiantes.getOrganizacion().getArbol().altura());
        igual("N21", "normal", "Preorden del árbol general (primeros nodos)",
              "[Universidad Técnica de Ambato, FISEI, Ingeniería en Software, 50 - Estudiante 50",
              t.estudiantes.getOrganizacion().getArbol().preorden().toString().substring(0,
                  "[Universidad Técnica de Ambato, FISEI, Ingeniería en Software, 50 - Estudiante 50".length()));

        // M1 búsquedas
        verdad("N22", "normal", "Buscar matrícula 60 funciona en vector, lista y ABB",
               t.estudiantes.buscarEnVector(60) != null && t.estudiantes.buscarEnLista(60) != null
               && t.estudiantes.buscarEnABB(60) != null);
        t.estudiantes.buscarEnVector(80); t.estudiantes.buscarEnABB(80);
        verdad("N23", "normal", "Comparación: para la matrícula 80 el ABB usa menos comparaciones que el vector (3 vs 7)",
               t.estudiantes.comparacionesABB() == 3 && t.estudiantes.comparacionesVector() == 7);

        // Grafo no dirigido: aristas bidireccionales
        verdad("N24", "normal", "Amistad es simétrica: Beto aparece entre los amigos de Ana y Ana entre los de Beto",
               t.social.amigos("Ana").toString().contains("Beto") && t.social.amigos("Beto").toString().contains("Ana"));

        // Eliminar vértice quita aristas entrantes
        SigacSistema u = nuevoSistema();
        u.laboratorios.retirarEquipo("SW1");
        igual("N25", "normal", "Retirar SW1 elimina también la arista entrante PC1→SW1 (BFS desde PC1)",
              "[PC1, PC3]", u.laboratorios.bfs("PC1").toString());
    }

    // =====================================================================
    // EXTREMAS
    // =====================================================================
    private static void extremas() {
        ABB<String> vacio = new ABB<>();
        verdad("E01", "extrema", "ABB vacío: buscar → null, eliminar → false, inorden → []",
               vacio.buscar(10) == null && !vacio.eliminar(10) && vacio.inorden().toString().equals("[]"));

        ABB<String> unico = new ABB<>();
        unico.insertar(5, "x");
        verdad("E02", "extrema", "ABB con un solo nodo: se elimina y queda vacío", unico.eliminar(5) && unico.estaVacio());

        SigacSistema s = nuevoSistema();
        s.estudiantes.eliminar(50);
        igual("E03", "extrema", "Eliminar la raíz (50) con dos hijos: sucesor 60 pasa a ser la raíz; preorden",
              "[60, 30, 20, 40, 70, 80]", s.estudiantes.preorden().toString());

        ABB<Integer> degenerado = new ABB<>();
        for (int i = 1; i <= 5; i++) degenerado.insertar(i, i);
        degenerado.buscar(5);
        verdad("E04", "extrema", "ABB degenerado (inserción ascendente 1..5): altura 5 y 5 comparaciones para buscar 5",
               degenerado.altura() == 5 && degenerado.getUltimasComparaciones() == 5);

        SigacSistema g = nuevoSistema();
        igual("E05", "extrema", "BFS desde el vértice aislado PC4", "[PC4]", g.laboratorios.bfs("PC4").toString());
        igual("E06", "extrema", "Desde PC4 todo lo demás es inalcanzable", "[PC1, SW1, SRV1, PC2, PC3]",
              g.laboratorios.noAlcanzables("PC4").toString());

        g.social.agregarUsuario("Zoe");
        igual("E07", "extrema", "Usuario sin amigos no recibe recomendaciones", "[]", g.social.recomendar("Zoe").toString());

        SigacSistema triangulo = new SigacSistema();
        triangulo.social.agregarUsuario("A"); triangulo.social.agregarUsuario("B"); triangulo.social.agregarUsuario("C");
        triangulo.social.agregarAmistad("A", "B"); triangulo.social.agregarAmistad("A", "C"); triangulo.social.agregarAmistad("B", "C");
        igual("E08", "extrema", "Si todos son amigos directos no hay recomendaciones (se excluyen amigos directos)",
              "[]", triangulo.social.recomendar("A").toString());

        VectorDinamico<Integer> v = new VectorDinamico<>();
        for (int i = 0; i < 100; i++) v.agregar(i);
        verdad("E09", "extrema", "El vector crece más allá de su capacidad inicial (100 elementos)",
               v.tamano() == 100 && v.obtener(99) == 99);

        Cola<Integer> c = new Cola<>();
        c.encolar(1); c.desencolar(); c.encolar(2);
        verdad("E10", "extrema", "Cola vaciada por completo y reutilizada conserva el orden", c.desencolar() == 2 && c.estaVacia());

        Pila<Integer> p = new Pila<>();
        p.apilar(1); p.apilar(2);
        verdad("E11", "extrema", "Pila: último en entrar, primero en salir", p.desapilar() == 2 && p.desapilar() == 1 && p.estaVacia());

        ListaEnlazada<Integer> l = new ListaEnlazada<>();
        l.agregarFinal(1); l.agregarFinal(2); l.agregarFinal(3);
        l.eliminar(3); l.agregarFinal(4);
        igual("E12", "extrema", "Lista enlazada: eliminar la cola y volver a agregar mantiene el enlace", "[1, 2, 4]", l.toString());
    }

    // =====================================================================
    // ERRÓNEAS (se espera una excepción con mensaje claro)
    // =====================================================================
    private static void erroneas() {
        SigacSistema s = nuevoSistema();
        Estudiante e90 = new Estudiante(90, "Nuevo", SigacSistema.FACULTAD, SigacSistema.CARRERA);

        lanza("R01", "Registrar una matrícula duplicada (50)", IllegalArgumentException.class,
              () -> s.estudiantes.registrar(new Estudiante(50, "Copia", SigacSistema.FACULTAD, SigacSistema.CARRERA)));
        lanza("R02", "Registrar un estudiante nulo", IllegalArgumentException.class, () -> s.estudiantes.registrar(null));
        lanza("R03", "Crear estudiante con matrícula 0", IllegalArgumentException.class,
              () -> new Estudiante(0, "X", "F", "C"));
        lanza("R04", "Crear estudiante con nombre vacío", IllegalArgumentException.class,
              () -> new Estudiante(1, "  ", "F", "C"));
        lanza("R05", "Eliminar una matrícula inexistente (999)", IllegalArgumentException.class, () -> s.estudiantes.eliminar(999));
        verdad("R06", "errónea", "Buscar una matrícula inexistente devuelve null (sin romper)",
               s.estudiantes.buscarEnVector(999) == null && s.estudiantes.buscarEnLista(999) == null
               && s.estudiantes.buscarEnABB(999) == null);

        lanza("R07", "Solicitud de un estudiante inexistente", IllegalArgumentException.class,
              () -> s.solicitudes.registrar(999, "PC1", "Motivo"));
        lanza("R08", "Solicitud de un equipo inexistente", IllegalArgumentException.class,
              () -> s.solicitudes.registrar(50, "PCX", "Motivo"));
        lanza("R09", "Solicitud con motivo vacío", IllegalArgumentException.class,
              () -> s.solicitudes.registrar(50, "PC1", ""));
        lanza("R10", "Atender con la cola vacía", IllegalStateException.class, () -> s.solicitudes.atender());

        SigacSistema limpio = new SigacSistema();
        lanza("R11", "Deshacer con el historial vacío", IllegalStateException.class, () -> limpio.estudiantes.deshacer());

        lanza("R12", "Conectar con un equipo inexistente", IllegalArgumentException.class,
              () -> s.laboratorios.conectar("PC1", "PCX", 1));
        lanza("R13", "Conectar una arista duplicada (PC1→SW1)", IllegalArgumentException.class,
              () -> s.laboratorios.conectar("PC1", "SW1", 5));
        lanza("R14", "Conectar un equipo consigo mismo (lazo)", IllegalArgumentException.class,
              () -> s.laboratorios.conectar("PC1", "PC1", 1));
        lanza("R15", "Conectar con peso no positivo", IllegalArgumentException.class,
              () -> s.laboratorios.conectar("PC4", "PC3", 0));
        lanza("R16", "Agregar un equipo duplicado", IllegalArgumentException.class, () -> s.laboratorios.agregarEquipo("PC1"));
        lanza("R17", "BFS desde un origen inexistente", IllegalArgumentException.class, () -> s.laboratorios.bfs("PCX"));
        lanza("R18", "BFS con origen nulo", IllegalArgumentException.class, () -> s.laboratorios.bfs(null));
        verdad("R19", "errónea", "Eliminar una arista que no existe devuelve false (sin romper)",
               !s.laboratorios.desconectar("PC4", "PC1"));

        lanza("R20", "Amistad de un usuario consigo mismo", IllegalArgumentException.class, () -> s.social.agregarAmistad("Ana", "Ana"));
        lanza("R21", "Amistad duplicada (Ana-Beto)", IllegalArgumentException.class, () -> s.social.agregarAmistad("Ana", "Beto"));
        lanza("R22", "Amistad con un usuario inexistente", IllegalArgumentException.class, () -> s.social.agregarAmistad("Ana", "Fulano"));
        lanza("R23", "Recomendar a un usuario inexistente", IllegalArgumentException.class, () -> s.social.recomendar("Fulano"));

        lanza("R24", "Pila rechaza elementos nulos", IllegalArgumentException.class, () -> new Pila<String>().apilar(null));
        lanza("R25", "Cola rechaza elementos nulos", IllegalArgumentException.class, () -> new Cola<String>().encolar(null));
        lanza("R26", "Desapilar una pila vacía", IllegalStateException.class, () -> new Pila<String>().desapilar());
        lanza("R27", "Vector fuera de rango", IndexOutOfBoundsException.class, () -> new VectorDinamico<String>().obtener(0));
        lanza("R28", "Árbol general: agregar hijo a un padre inexistente", IllegalArgumentException.class,
              () -> s.estudiantes.getOrganizacion().getArbol().agregarHijo("No existe", "Hijo"));
        lanza("R29", "Árbol general: eliminar la raíz", IllegalArgumentException.class,
              () -> s.estudiantes.getOrganizacion().getArbol().eliminar(SigacSistema.UNIVERSIDAD));

        // Consistencia: tras una operación fallida los datos no cambian
        s.estudiantes.registrar(e90);
        try { s.estudiantes.registrar(e90); } catch (IllegalArgumentException ignorado) { }
        igual("R30", "errónea", "Un registro duplicado fallido no corrompe el ABB (se mantiene una sola copia de 90)",
              "[20, 30, 40, 50, 60, 70, 80, 90]", s.estudiantes.inorden().toString());
    }

    // =====================================================================
    // Utilidades de prueba
    // =====================================================================
    private static SigacSistema nuevoSistema() {
        SigacSistema s = new SigacSistema();
        s.cargarCasoIntegrador();
        return s;
    }

    private static void igual(String id, String tipo, String descripcion, String esperado, String obtenido) {
        registrar(id, tipo, descripcion, esperado, esperado.equals(obtenido),
                  esperado.equals(obtenido) ? null : "obtenido: " + obtenido);
    }

    private static void verdad(String id, String tipo, String descripcion, boolean condicion) {
        registrar(id, tipo, descripcion, "se cumple la condición", condicion, null);
    }

    private static void lanza(String id, String descripcion, Class<? extends Throwable> esperada, Runnable accion) {
        boolean ok;
        String detalle = null;
        try {
            accion.run();
            ok = false;
            detalle = "no lanzó excepción";
        } catch (Throwable t) {
            ok = esperada.isInstance(t) && t.getMessage() != null && !t.getMessage().isBlank();
            if (!ok) detalle = "lanzó " + t.getClass().getSimpleName();
        }
        registrar(id, "errónea", descripcion, "lanza " + esperada.getSimpleName() + " con mensaje", ok, detalle);
    }

    private static void registrar(String id, String tipo, String descripcion, String esperado, boolean ok, String detalle) {
        total++;
        if (!ok) fallidas++;
        if (modoMarkdown) {
            md.append("| ").append(id).append(" | ").append(tipo).append(" | ").append(descripcion).append(" | ")
              .append(esperado.replace("|", "\\|")).append(" | ").append(ok ? "✅ Aprobada" : "❌ Falló").append(" |\n");
        } else {
            System.out.println((ok ? "[OK]    " : "[FALLA] ") + id + " (" + tipo + ") " + descripcion
                               + (detalle != null ? "  → " + detalle : ""));
        }
    }
}

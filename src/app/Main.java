package app;

import estructuras.ListaEnlazada;
import estructuras.VectorDinamico;
import modelo.Estudiante;
import modelo.Recomendacion;
import modelo.Solicitud;
import servicios.SigacSistema;

import java.util.Scanner;

/**
 * Menú de consola de SIGAC-UTA organizado por módulos.
 * Salida en texto simple, sin colores ni caracteres decorativos.
 * Uso: java -cp out app.Main
 */
public class Main {

    private static final SigacSistema sistema = new SigacSistema();

    public static void main(String[] args) {
        int opcion;
        do {
            Consola.titulo("SIGAC-UTA - Gestion Academica y Conectividad");
            Consola.linea("Estado: " + sistema.estudiantes.tamano() + " estudiantes, "
                    + sistema.solicitudes.pendientes() + " solicitudes pendientes, "
                    + sistema.laboratorios.numEquipos() + " equipos, "
                    + sistema.social.usuarios().tamano() + " usuarios");
            Consola.subtitulo("MENÚ PRINCIPAL");
            Consola.opcion("1", "Estudiantes                      (M1)");
            Consola.opcion("2", "Atención e historial             (M2)");
            Consola.opcion("3", "Jerarquía académica y ABB        (M3)");
            Consola.opcion("4", "Red de laboratorios              (M4)");
            Consola.opcion("5", "Red social y recomendaciones     (M5)");
            Consola.opcion("6", "Cargar el caso integrador de la guía");
            Consola.opcion("0", "Salir");
            opcion = Consola.leerOpcion();
            switch (opcion) {
                case 1: menuEstudiantes(); break;
                case 2: menuAtencion(); break;
                case 3: menuArboles(); break;
                case 4: menuLaboratorios(); break;
                case 5: menuSocial(); break;
                case 6: accion(Main::cargarCaso); break;
                case 0: break;
                default: Consola.error("Opción no válida. Elija un número del menú."); Consola.pausa();
            }
        } while (opcion != 0);
        Consola.ok("Hasta pronto.");
    }

    // =====================================================================
    // Submenús
    // =====================================================================

    private static void menuEstudiantes() {
        int op;
        do {
            Consola.subtitulo("ESTUDIANTES (M1)");
            Consola.opcion("1", "Registrar estudiante");
            Consola.opcion("2", "Listar estudiantes");
            Consola.opcion("3", "Buscar por matrícula y comparar estructuras");
            Consola.opcion("4", "Eliminar estudiante");
            Consola.opcion("0", "Volver");
            op = Consola.leerOpcion();
            switch (op) {
                case 1: accion(Main::registrarEstudiante); break;
                case 2: accion(Main::listarEstudiantes); break;
                case 3: accion(Main::buscarEstudiante); break;
                case 4: accion(Main::eliminarEstudiante); break;
                case 0: break;
                default: opcionInvalida();
            }
        } while (op != 0);
    }

    private static void menuAtencion() {
        int op;
        do {
            Consola.subtitulo("ATENCIÓN E HISTORIAL (M2)");
            Consola.opcion("1", "Registrar solicitud de laboratorio");
            Consola.opcion("2", "Atender siguiente solicitud (FIFO)");
            Consola.opcion("3", "Ver solicitudes pendientes");
            Consola.opcion("4", "Deshacer última operación (LIFO)");
            Consola.opcion("5", "Ver historial de operaciones");
            Consola.opcion("0", "Volver");
            op = Consola.leerOpcion();
            switch (op) {
                case 1: accion(Main::registrarSolicitud); break;
                case 2: accion(() -> Consola.ok("Atendida: " + sistema.solicitudes.atender())); break;
                case 3: accion(() -> Consola.info("Pendientes (" + sistema.solicitudes.pendientes() + "): " + sistema.solicitudes.mostrar())); break;
                case 4: accion(() -> Consola.ok(sistema.estudiantes.deshacer())); break;
                case 5: accion(() -> Consola.info("Historial (" + sistema.estudiantes.operacionesEnHistorial() + "): " + sistema.estudiantes.mostrarHistorial())); break;
                case 0: break;
                default: opcionInvalida();
            }
        } while (op != 0);
    }

    private static void menuArboles() {
        int op;
        do {
            Consola.subtitulo("JERARQUÍA ACADÉMICA Y ABB (M3)");
            Consola.opcion("1", "Ver jerarquía Universidad > Facultad > Carrera > Estudiantes");
            Consola.opcion("2", "Ver recorridos del ABB (preorden, inorden, posorden)");
            Consola.opcion("0", "Volver");
            op = Consola.leerOpcion();
            switch (op) {
                case 1: accion(() -> Consola.linea("\n" + sistema.estudiantes.getOrganizacion().mostrar())); break;
                case 2: accion(Main::mostrarRecorridos); break;
                case 0: break;
                default: opcionInvalida();
            }
        } while (op != 0);
    }

    private static void menuLaboratorios() {
        int op;
        do {
            Consola.subtitulo("RED DE LABORATORIOS (M4)");
            Consola.opcion("1", "Ver la red");
            Consola.opcion("2", "Recorrido en anchura (BFS)");
            Consola.opcion("3", "Recorrido en profundidad (DFS)");
            Consola.opcion("4", "Equipos no alcanzables desde un origen");
            Consola.opcion("5", "Agregar equipo");
            Consola.opcion("6", "Conectar dos equipos");
            Consola.opcion("7", "Eliminar una conexión");
            Consola.opcion("0", "Volver");
            op = Consola.leerOpcion();
            switch (op) {
                case 1: accion(Main::verRed); break;
                case 2: accion(() -> recorrido(true)); break;
                case 3: accion(() -> recorrido(false)); break;
                case 4: accion(Main::noAlcanzables); break;
                case 5: accion(() -> {
                    sistema.laboratorios.agregarEquipo(Consola.leerTexto("Nombre del nuevo equipo"));
                    Consola.ok("Equipo agregado.");
                }); break;
                case 6: accion(Main::conectar); break;
                case 7: accion(Main::desconectar); break;
                case 0: break;
                default: opcionInvalida();
            }
        } while (op != 0);
    }

    private static void menuSocial() {
        int op;
        do {
            Consola.subtitulo("RED SOCIAL Y RECOMENDACIONES (M5)");
            Consola.opcion("1", "Ver amistades");
            Consola.opcion("2", "Agregar usuario");
            Consola.opcion("3", "Agregar amistad");
            Consola.opcion("4", "Recomendar contactos (segundo grado)");
            Consola.opcion("0", "Volver");
            op = Consola.leerOpcion();
            switch (op) {
                case 1: accion(Main::verAmistades); break;
                case 2: accion(() -> {
                    sistema.social.agregarUsuario(Consola.leerTexto("Nombre del nuevo usuario"));
                    Consola.ok("Usuario agregado.");
                }); break;
                case 3: accion(Main::agregarAmistad); break;
                case 4: accion(Main::recomendar); break;
                case 0: break;
                default: opcionInvalida();
            }
        } while (op != 0);
    }

    // =====================================================================
    // Acciones
    // =====================================================================

    /** Ejecuta una acción mostrando los errores de validación sin cerrar el programa. */
    private static void accion(Runnable a) {
        try {
            a.run();
        } catch (IllegalArgumentException | IllegalStateException ex) {
            Consola.error(ex.getMessage());
        }
        Consola.pausa();
    }

    private static void opcionInvalida() {
        Consola.error("Opción no válida. Elija un número del menú.");
        Consola.pausa();
    }

    private static void registrarEstudiante() {
        int m = Consola.leerEntero("Matrícula (entero positivo)");
        String nombre = Consola.leerTexto("Nombre completo");
        Estudiante e = new Estudiante(m, nombre, SigacSistema.FACULTAD, SigacSistema.CARRERA);
        sistema.estudiantes.registrar(e);
        Consola.ok("Estudiante registrado: " + e);
    }

    private static void listarEstudiantes() {
        VectorDinamico<Estudiante> todos = sistema.estudiantes.copiaEstudiantes();
        if (todos.estaVacio()) { Consola.info("Aún no hay estudiantes registrados."); return; }
        String[][] filas = new String[todos.tamano()][];
        for (int i = 0; i < filas.length; i++) {
            Estudiante e = todos.obtener(i);
            filas[i] = new String[] {"" + e.getMatricula(), e.getNombre(), e.getCarrera()};
        }
        Consola.tabla(new String[] {"Matrícula", "Nombre", "Carrera"}, filas);
    }

    private static void mostrarMatriculas() {
        Consola.info("Matrículas registradas: " + Consola.unir(sistema.estudiantes.inorden(), ", "));
    }

    private static void buscarEstudiante() {
        mostrarMatriculas();
        int m = Consola.leerEntero("Matrícula a buscar");
        Estudiante e = sistema.estudiantes.buscarEnVector(m);
        sistema.estudiantes.buscarEnLista(m);
        sistema.estudiantes.buscarEnABB(m);
        if (e == null) Consola.info("No existe la matrícula " + m + " (se muestran igualmente las comparaciones).");
        else Consola.ok("Encontrado: " + e);
        Consola.tabla(new String[] {"Estructura", "Comparaciones", "Complejidad"}, new String[][] {
            {"Vector (secuencial)", "" + sistema.estudiantes.comparacionesVector(), "O(n)"},
            {"Lista enlazada (secuencial)", "" + sistema.estudiantes.comparacionesLista(), "O(n)"},
            {"ABB", "" + sistema.estudiantes.comparacionesABB(), "O(h)"}
        });
    }

    private static void eliminarEstudiante() {
        mostrarMatriculas();
        int m = Consola.leerEntero("Matrícula a eliminar");
        Estudiante e = sistema.estudiantes.buscarEnABB(m);
        if (e == null) throw new IllegalArgumentException("No existe un estudiante con la matrícula " + m + ".");
        if (!Consola.confirmar("Se eliminará " + e + ". ¿Confirma?")) { Consola.info("Operación cancelada."); return; }
        sistema.estudiantes.eliminar(m);
        Consola.ok("Estudiante eliminado. Puede recuperarlo con 'Deshacer' en el menú de Atención e historial.");
    }

    private static void registrarSolicitud() {
        Consola.info("Equipos disponibles: " + Consola.unir(sistema.laboratorios.equipos(), ", "));
        mostrarMatriculas();
        int m = Consola.leerEntero("Matrícula del solicitante");
        String equipo = Consola.leerTexto("Equipo");
        String motivo = Consola.leerTexto("Motivo");
        Solicitud s = sistema.solicitudes.registrar(m, equipo, motivo);
        Consola.ok("Solicitud registrada: " + s);
    }

    private static void mostrarRecorridos() {
        Consola.tabla(new String[] {"Recorrido", "Resultado"}, new String[][] {
            {"Preorden", Consola.unir(sistema.estudiantes.preorden(), ", ")},
            {"Inorden", Consola.unir(sistema.estudiantes.inorden(), ", ")},
            {"Posorden", Consola.unir(sistema.estudiantes.posorden(), ", ")}
        });
        Consola.info("Altura del ABB: " + sistema.estudiantes.alturaABB());
    }

    private static void verRed() {
        if (sistema.laboratorios.numEquipos() == 0) { Consola.info("La red está vacía."); return; }
        tablaAdyacencia("Equipo", "Conexiones salientes (peso)", sistema.laboratorios.mostrar(), false);
        Consola.info(sistema.laboratorios.numEquipos() + " equipos, " + sistema.laboratorios.numConexiones() + " conexiones dirigidas.");
    }

    private static void recorrido(boolean anchura) {
        Consola.info("Equipos disponibles: " + Consola.unir(sistema.laboratorios.equipos(), ", "));
        String origen = Consola.leerTexto("Equipo de origen");
        estructuras.ListaEnlazada<String> orden = anchura ? sistema.laboratorios.bfs(origen) : sistema.laboratorios.dfs(origen);
        Consola.ok((anchura ? "BFS" : "DFS") + " desde " + origen + ": " + Consola.unir(orden, ", "));
        Consola.info("Alcanzó " + orden.tamano() + " de " + sistema.laboratorios.numEquipos() + " equipos.");
    }

    private static void noAlcanzables() {
        Consola.info("Equipos disponibles: " + Consola.unir(sistema.laboratorios.equipos(), ", "));
        String origen = Consola.leerTexto("Equipo de origen");
        Consola.ok("No alcanzables desde " + origen + ": " + Consola.unir(sistema.laboratorios.noAlcanzables(origen), ", "));
    }

    private static void conectar() {
        Consola.info("Equipos disponibles: " + Consola.unir(sistema.laboratorios.equipos(), ", "));
        String o = Consola.leerTexto("Origen");
        String d = Consola.leerTexto("Destino");
        int peso = Consola.leerEntero("Peso (latencia, entero positivo)");
        sistema.laboratorios.conectar(o, d, peso);
        Consola.ok("Conexion creada: " + o + " hacia " + d + " (peso " + peso + ")");
    }

    private static void desconectar() {
        verRed();
        String o = Consola.leerTexto("Origen de la conexión");
        String d = Consola.leerTexto("Destino de la conexión");
        if (sistema.laboratorios.desconectar(o, d)) Consola.ok("Conexion eliminada: " + o + " hacia " + d);
        else Consola.info("Esa conexión no existía.");
    }

    private static void verAmistades() {
        if (sistema.social.usuarios().estaVacia()) { Consola.info("Aún no hay usuarios."); return; }
        tablaAdyacencia("Usuario", "Amigos", sistema.social.mostrar(), true);
    }

    private static void agregarAmistad() {
        Consola.info("Usuarios disponibles: " + Consola.unir(sistema.social.usuarios(), ", "));
        String a = Consola.leerTexto("Primer usuario");
        String b = Consola.leerTexto("Segundo usuario");
        sistema.social.agregarAmistad(a, b);
        Consola.ok("Amistad registrada: " + a + " - " + b);
    }

    private static void recomendar() {
        Consola.info("Usuarios disponibles: " + Consola.unir(sistema.social.usuarios(), ", "));
        String u = Consola.leerTexto("Usuario");
        VectorDinamico<Recomendacion> r = sistema.social.recomendar(u);
        if (r.estaVacio()) { Consola.info("No hay recomendaciones para " + u + "."); return; }
        String[][] filas = new String[r.tamano()][];
        for (int i = 0; i < filas.length; i++)
            filas[i] = new String[] {"" + (i + 1), r.obtener(i).getContacto(), "" + r.obtener(i).getAmigosEnComun()};
        Consola.ok("Contactos sugeridos para " + u + ":");
        Consola.tabla(new String[] {"#", "Contacto sugerido", "Amigos en común"}, filas);
    }

    private static void cargarCaso() {
        if (sistema.estudiantes.tamano() > 0 || sistema.laboratorios.numEquipos() > 0 || !sistema.social.usuarios().estaVacia())
            throw new IllegalStateException("El caso integrador solo se carga con el sistema vacío (reinicie el programa).");
        sistema.cargarCasoIntegrador();
        Consola.ok("Caso integrador cargado: 7 estudiantes, 6 equipos y 5 usuarios.");
    }

    /** Convierte las líneas "Nombre: a(1), b(2)" del grafo en una tabla de dos columnas. */
    private static void tablaAdyacencia(String col1, String col2, String texto, boolean ocultarPesos) {
        String[] lineas = texto.split("\n");
        String[][] filas = new String[lineas.length][];
        for (int i = 0; i < lineas.length; i++) {
            String[] partes = lineas[i].split(": ", 2);
            String detalle = partes.length > 1 ? partes[1] : "";
            if (ocultarPesos) detalle = detalle.replaceAll("\\(\\d+\\)", "");
            filas[i] = new String[] {partes[0], detalle};
        }
        Consola.tabla(new String[] {col1, col2}, filas);
    }

    // =====================================================================
    // Consola (integrada en Main para no requerir un archivo adicional)
    // =====================================================================

    /** Utilidades de presentación y lectura en texto simple. */
    private static final class Consola {

        private static final Scanner IN = new Scanner(System.in);

        private Consola() { }

        // ---------- Mensajes ----------

        static void titulo(String texto) { System.out.println("\n" + texto); }
        static void subtitulo(String texto) { System.out.println("\n" + texto); }
        static void ok(String mensaje) { System.out.println("OK: " + mensaje); }
        static void error(String mensaje) { System.out.println("Error: " + mensaje); }
        static void info(String mensaje) { System.out.println(mensaje); }
        static void linea(String texto) { System.out.println(texto); }
        static void opcion(String numero, String texto) { System.out.println("  " + numero + ". " + texto); }

        // ---------- Tablas ----------

        /** Muestra columnas alineadas con espacios, sin bordes. */
        static void tabla(String[] encabezados, String[][] filas) {
            int[] ancho = new int[encabezados.length];
            for (int i = 0; i < ancho.length; i++) ancho[i] = encabezados[i].length();
            for (String[] fila : filas)
                for (int i = 0; i < ancho.length; i++) ancho[i] = Math.max(ancho[i], fila[i].length());

            imprimirFila(encabezados, ancho);
            for (String[] fila : filas) imprimirFila(fila, ancho);
        }

        private static void imprimirFila(String[] celdas, int[] ancho) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < celdas.length; i++) {
                if (i > 0) sb.append("   ");
                sb.append(celdas[i]);
                if (i < celdas.length - 1) sb.append(" ".repeat(ancho[i] - celdas[i].length()));
            }
            System.out.println(sb);
        }

        /** Une una lista con un separador, p. ej. ", ". */
        static String unir(ListaEnlazada<?> lista, String separador) {
            if (lista.estaVacia()) return "(ninguno)";
            StringBuilder sb = new StringBuilder();
            for (Object o : lista) {
                if (sb.length() > 0) sb.append(separador);
                sb.append(o);
            }
            return sb.toString();
        }

        // ---------- Lectura ----------

        /** Lee la opción de un menú: devuelve -1 si no es un número y 0 (volver/salir) si se acabó la entrada. */
        static int leerOpcion() {
            System.out.print("Elija una opcion: ");
            if (!IN.hasNextLine()) return 0;
            try {
                return Integer.parseInt(IN.nextLine().trim());
            } catch (NumberFormatException e) {
                return -1;
            }
        }

        static String leerTexto(String mensaje) {
            System.out.print(mensaje + ": ");
            if (!IN.hasNextLine()) throw new IllegalStateException("Se termino la entrada de datos.");
            return IN.nextLine().trim();
        }

        static int leerEntero(String mensaje) {
            while (true) {
                String linea = leerTexto(mensaje);
                try {
                    return Integer.parseInt(linea);
                } catch (NumberFormatException e) {
                    error("Escriba un numero entero (sin letras ni espacios).");
                }
            }
        }

        static boolean confirmar(String mensaje) {
            String r = leerTexto(mensaje + " (s/n)");
            return r.equalsIgnoreCase("s") || r.equalsIgnoreCase("si") || r.equalsIgnoreCase("sí");
        }

        static void pausa() {
            System.out.print("Presione ENTER para continuar...");
            if (IN.hasNextLine()) IN.nextLine();
            System.out.println();
        }
    }
}

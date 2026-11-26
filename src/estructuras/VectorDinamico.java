package estructuras;

/**
 * Vector (arreglo) dinámico que duplica su capacidad al llenarse.
 * agregar O(1) amortizado, obtener O(1), eliminarEn O(n) por el desplazamiento.
 */
public class VectorDinamico<T> {

    private Object[] datos = new Object[4];
    private int tamano;

    public void agregar(T dato) {
        if (dato == null) throw new IllegalArgumentException("No se permiten elementos nulos.");
        if (tamano == datos.length) {
            Object[] nuevo = new Object[datos.length * 2];
            for (int i = 0; i < tamano; i++) nuevo[i] = datos[i];
            datos = nuevo;
        }
        datos[tamano++] = dato;
    }

    @SuppressWarnings("unchecked")
    public T obtener(int i) {
        validar(i);
        return (T) datos[i];
    }

    public void establecer(int i, T dato) {
        validar(i);
        if (dato == null) throw new IllegalArgumentException("No se permiten elementos nulos.");
        datos[i] = dato;
    }

    @SuppressWarnings("unchecked")
    public T eliminarEn(int i) {
        validar(i);
        T eliminado = (T) datos[i];
        for (int k = i; k < tamano - 1; k++) datos[k] = datos[k + 1];
        datos[--tamano] = null;
        return eliminado;
    }

    public int tamano() { return tamano; }
    public boolean estaVacio() { return tamano == 0; }

    private void validar(int i) {
        if (i < 0 || i >= tamano) throw new IndexOutOfBoundsException("Índice fuera de rango: " + i);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < tamano; i++) {
            if (i > 0) sb.append(", ");
            sb.append(datos[i]);
        }
        return sb.append("]").toString();
    }
}


package construirtda;

import java.util.Vector;

public class Empaquetadora {
    private int max;
    private Vector<String> almacen;

    public Empaquetadora(int max) {
        this.max = max;
        this.almacen = new Vector<>(max);
    }

    public void agregarElemento(String elemento) {
        if (almacen.size() < max) {
            almacen.add(elemento);
        }
    }

    public boolean estaLleno() {
        return almacen.size() == max;
    }

    public paquete empaquetar() {
        if (estaLleno()) {
            paquete p = new paquete(new Vector<>(almacen));
            almacen.clear();
            return p;
        }
        return null;
    }

    public int getCantidad() {
        return almacen.size();
    }

    public boolean tieneRestantes() {
        return !almacen.isEmpty();
    }

    public Vector<String> getRestantes() {
        return almacen;
    }
}

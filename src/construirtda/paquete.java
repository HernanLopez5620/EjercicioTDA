
package construirtda;
import java.util.Vector;

public class paquete {
   private Vector<String> contenido;

    public paquete(Vector<String> contenido) {
        this.contenido = contenido;
    }

    @Override
    public String toString() {
        return "" + contenido;
    }
}

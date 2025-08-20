package mbernardoc.uea.tareasemana10;

import java.util.HashSet;
import java.util.Set;

/*
 * Esta clase genera los ciudadanos ficticios.
 * Tambien permite seleccionar subconjuntos para simular vacunados.
 */
public class GeneradorDatos {

    // Genera 500 ciudadanos ficticios con nombres como "Ciudadano 1", "Ciudadano 2", etc.
    public static Set<Ciudadano> generarCiudadanos() {
        Set<Ciudadano> ciudadanos = new HashSet<>();
        for (int i = 1; i <= 500; i++) {
            ciudadanos.add(new Ciudadano(i, "Ciudadano " + i));
        }
        return ciudadanos;
    }

    // Selecciona un grupo de ciudadanos a partir de un conjunto
    public static Set<Ciudadano> seleccionarSubconjunto(Set<Ciudadano> ciudadanos, int cantidad, int offset) {
        Set<Ciudadano> seleccionados = new HashSet<>();
        int contador = 0;
        for (Ciudadano c : ciudadanos) {
            if (contador >= offset && contador < offset + cantidad) {
                seleccionados.add(c);
            }
            contador++;
        }
        return seleccionados;
    }
}

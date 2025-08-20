package mbernardoc.uea.tareasemana10;

import java.util.Set;
import java.util.HashSet;

/*
 * Esta clase aplica operaciones de teoria de conjuntos
 * para obtener los listados solicitados.
 */
public class ProcesadorVacunacion {

    // Obtiene los ciudadanos que no se vacunaron
    public static Set<Ciudadano> noVacunados(Set<Ciudadano> todos, Set<Ciudadano> pfizer, Set<Ciudadano> astra) {
        Set<Ciudadano> vacunados = new HashSet<>(pfizer);
        vacunados.addAll(astra);
        Set<Ciudadano> resultado = new HashSet<>(todos);
        resultado.removeAll(vacunados);
        return resultado;
    }

    // Obtiene los ciudadanos que recibieron ambas dosis
    public static Set<Ciudadano> ambasDosis(Set<Ciudadano> pfizer, Set<Ciudadano> astra) {
        Set<Ciudadano> resultado = new HashSet<>(pfizer);
        resultado.retainAll(astra);
        return resultado;
    }

    // Obtiene los ciudadanos que solo recibieron Pfizer
    public static Set<Ciudadano> soloPfizer(Set<Ciudadano> pfizer, Set<Ciudadano> astra) {
        Set<Ciudadano> resultado = new HashSet<>(pfizer);
        resultado.removeAll(astra);
        return resultado;
    }

    // Obtiene los ciudadanos que solo recibieron AstraZeneca
    public static Set<Ciudadano> soloAstra(Set<Ciudadano> pfizer, Set<Ciudadano> astra) {
        Set<Ciudadano> resultado = new HashSet<>(astra);
        resultado.removeAll(pfizer);
        return resultado;
    }
}

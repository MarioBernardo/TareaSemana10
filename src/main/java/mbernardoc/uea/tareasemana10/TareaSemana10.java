package mbernardoc.uea.tareasemana10;

import java.util.Set;

/*
 * Programa que simula la campaña de vacunacion contra el COVID-19.
 * El programa debe:
 *   - Generar 500 ciudadanos ficticios.
 *   - Seleccionar 75 ciudadanos vacunados con Pfizer.
 *   - Seleccionar 75 ciudadanos vacunados con AstraZeneca.
 *   - Aplicar operaciones de conjuntos para:
 *       1. Ciudadanos no vacunados.
 *       2. Ciudadanos que recibieron ambas dosis.
 *       3. Ciudadanos que solo recibieron Pfizer.
 *       4. Ciudadanos que solo recibieron AstraZeneca.
 * El resultado se muestra en consola.
 */
public class TareaSemana10 {
    public static void main(String[] args) {
        // Genera los 500 ciudadanos
        Set<Ciudadano> todos = GeneradorDatos.generarCiudadanos();

        // Selecciona 75 ciudadanos con Pfizer y 75 con AstraZeneca
        Set<Ciudadano> pfizer = GeneradorDatos.seleccionarSubconjunto(todos, 75, 0);
        Set<Ciudadano> astra = GeneradorDatos.seleccionarSubconjunto(todos, 75, 50);

        // Aplica operaciones de teoria de conjuntos
        Set<Ciudadano> noVacunados = ProcesadorVacunacion.noVacunados(todos, pfizer, astra);
        Set<Ciudadano> ambasDosis = ProcesadorVacunacion.ambasDosis(pfizer, astra);
        Set<Ciudadano> soloPfizer = ProcesadorVacunacion.soloPfizer(pfizer, astra);
        Set<Ciudadano> soloAstra = ProcesadorVacunacion.soloAstra(pfizer, astra);

        // Muestra resultados en consola
        System.out.println("----- RESULTADOS -----");
        System.out.println("No vacunados: " + noVacunados.size());
        System.out.println("Ambas dosis: " + ambasDosis.size());
        System.out.println("Solo Pfizer: " + soloPfizer.size());
        System.out.println("Solo AstraZeneca: " + soloAstra.size());
    }
}

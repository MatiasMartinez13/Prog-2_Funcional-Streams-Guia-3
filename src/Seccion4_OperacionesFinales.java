import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Seccion4_OperacionesFinales {

    public static void main(String[] args) {

        System.out.println("=== SECCIÓN 4: Operaciones Finales y Clase Optional ===\n");

        // -------------------------------------------------------
        // Ejercicio 4.1: Comprobaciones lógicas
        // -------------------------------------------------------
        System.out.println("--- Ejercicio 4.1: anyMatch, allMatch, noneMatch ---");

        // Nota: cada operación necesita su propio Stream porque un Stream no se puede reutilizar
        boolean hayMayorA5 = Stream.of(2, 5, 7, 3, 6, 2, 3).anyMatch(n -> n > 5);
        System.out.println("¿Alguno mayor a 5? (anyMatch): " + hayMayorA5);

        boolean todosMayorA1 = Stream.of(2, 5, 7, 3, 6, 2, 3).allMatch(n -> n > 1);
        System.out.println("¿Todos mayores a 1? (allMatch): " + todosMayorA1);

        boolean ningunoCero = Stream.of(2, 5, 7, 3, 6, 2, 3).noneMatch(n -> n == 0);
        System.out.println("¿Ninguno es 0? (noneMatch): " + ningunoCero);

        // -------------------------------------------------------
        // Ejercicio 4.2: Búsqueda y Clase Optional
        // -------------------------------------------------------
        System.out.println("\n--- Ejercicio 4.2: findFirst y Optional ---");

        Optional<Integer> primerPar = Stream.of(1, 3, 4, 7, 8, 2)
                .filter(n -> n % 2 == 0)
                .findFirst();

        if (primerPar.isPresent()) {
            System.out.println("Se encontró un número par: " + primerPar.get());
        } else {
            System.out.println("No se encontró ningún número par.");
        }

        // -------------------------------------------------------
        // Ejercicio 4.3: Reducción
        // -------------------------------------------------------
        System.out.println("\n--- Ejercicio 4.3: reduce ---");

        Optional<Integer> suma = Stream.of(1, 2, 3, 4, 5)
                .reduce((a, b) -> a + b);

        System.out.println("Suma de todos los elementos: " + suma.get());

        // -------------------------------------------------------
        // Ejercicio 4.4: Reducción a Colección
        // -------------------------------------------------------
        System.out.println("\n--- Ejercicio 4.4: collect a List y a Map ---");

        // distinct + collect a List
        List<Integer> sinDuplicados = Stream.of(1, 3, 3, 2, 5, 1, 4, 2)
                .distinct()
                .collect(Collectors.toList());

        System.out.println("Lista sin duplicados: " + sinDuplicados);

        // collect a Map usando clase Persona
        List<Persona> personas = Arrays.asList(
                new Persona("11111111A", "Carlos"),
                new Persona("22222222B", "Maria"),
                new Persona("33333333C", "Juan")
        );

        Map<String, String> mapaPersonas = personas.stream()
                .collect(Collectors.toMap(p -> p.getDni(), p -> p.getNombre()));

        System.out.println("Mapa DNI -> Nombre:");
        mapaPersonas.forEach((dni, nombre) -> System.out.println("  " + dni + " -> " + nombre));
    }
}
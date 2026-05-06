import java.util.stream.Stream;

public class Seccion2_Streams {

    public static void main(String[] args) {

        System.out.println("=== SECCIÓN 2: Creación, Filtrado y Extracción de Datos en Streams ===\n");

        // -------------------------------------------------------
        // Ejercicio 2.1: Creación y Extracción
        // -------------------------------------------------------
        System.out.println("--- Ejercicio 2.1: Creación y Extracción ---");

        // Stream original: [2, 5, 3, 3, 6, 2, 4]
        // distinct() -> [2, 5, 3, 6, 4]
        // skip(1)    -> [5, 3, 6, 4]
        // limit(3)   -> [5, 3, 6]
        long cantidad = Stream.of(2, 5, 3, 3, 6, 2, 4)
                .distinct()
                .skip(1)
                .limit(3)
                .count();

        System.out.println("Total de elementos resultantes: " + cantidad);

        // -------------------------------------------------------
        // Ejercicio 2.2: Filtrado y Procesamiento Intermedio
        // -------------------------------------------------------
        System.out.println("\n--- Ejercicio 2.2: Filtrado y peek ---");

        System.out.println("Elementos mayores a 3 (impresos con peek):");

        long totalMayoresA3 = Stream.of(1, 4, 2, 6, 3, 5, 7)
                .filter(s -> s > 3)
                .peek(n -> System.out.println("  peek: " + n))
                .count();

        System.out.println("Total de elementos mayores a 3: " + totalMayoresA3);
    }
}
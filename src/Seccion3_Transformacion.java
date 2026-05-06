import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class Seccion3_Transformacion {

    public static void main(String[] args) {

        System.out.println("=== SECCIÓN 3: Transformación, Aplanamiento y Ordenación ===\n");

        // -------------------------------------------------------
        // Ejercicio 3.1: Transformación con map
        // -------------------------------------------------------
        System.out.println("--- Ejercicio 3.1: map a mayúsculas ---");

        Stream.of("Juan", "Maria", "Ana")
                .map(s -> s.toUpperCase())
                .forEach(System.out::println);

        // -------------------------------------------------------
        // Ejercicio 3.2: mapToInt y sum
        // -------------------------------------------------------
        System.out.println("\n--- Ejercicio 3.2: mapToInt y sum ---");

        int totalLetras = Stream.of("Juan", "Maria", "Ana")
                .mapToInt(s -> s.length())
                .sum();

        System.out.println("Suma total de letras: " + totalLetras);

        // -------------------------------------------------------
        // Ejercicio 3.3: Aplanamiento con flatMap
        // -------------------------------------------------------
        System.out.println("\n--- Ejercicio 3.3: flatMap ---");

        List<List<String>> datos = Arrays.asList(
                Arrays.asList("Juan", "Ana", "Carlos"),
                Arrays.asList("Pedro", "Maria", "Luis"),
                Arrays.asList("Elena", "Tom", "Valentina")
        );

        long nombresMayores4 = datos.stream()
                .flatMap(l -> l.stream())
                .filter(nombre -> nombre.length() > 4)
                .count();

        System.out.println("Nombres con más de 4 caracteres: " + nombresMayores4);

        // -------------------------------------------------------
        // Ejercicio 3.4: Ordenación
        // -------------------------------------------------------
        System.out.println("\n--- Ejercicio 3.4: sorted() ---");

        System.out.println("Orden natural (alfabético):");
        Stream.of("Banana", "Manzana", "Uva", "Kiwi", "Pera")
                .sorted()
                .forEach(System.out::println);

        System.out.println("\nOrden por longitud:");
        Stream.of("Banana", "Manzana", "Uva", "Kiwi", "Pera")
                .sorted((a, b) -> a.length() - b.length())
                .forEach(System.out::println);
    }
}
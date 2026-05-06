import java.util.Arrays;
import java.util.List;
import java.util.function.*;

public class Seccion1_Lambdas {

    public static void main(String[] args) {

        System.out.println("=== SECCIÓN 1: Expresiones Lambda e Interfaces Funcionales ===\n");

        // -------------------------------------------------------
        // Ejercicio 1.1: Interfaces Funcionales Base
        // -------------------------------------------------------
        System.out.println("--- Ejercicio 1.1: Interfaces Base ---");

        // 1. Predicate<Integer>: devuelve true si el número es par
        Predicate<Integer> esPar = n -> n % 2 == 0;
        System.out.println("¿4 es par? " + esPar.test(4));
        System.out.println("¿7 es par? " + esPar.test(7));

        // 2. Function<String, Integer>: devuelve la longitud de una cadena
        Function<String, Integer> longitud = s -> s.length();
        System.out.println("Longitud de 'Hola': " + longitud.apply("Hola"));

        // 3. Consumer<Integer>: imprime el número recibido
        Consumer<Integer> imprimir = n -> System.out.println("Número: " + n);
        imprimir.accept(42);

        // 4. Supplier<Double>: devuelve un número aleatorio
        Supplier<Double> aleatorio = () -> Math.random();
        System.out.println("Número aleatorio: " + aleatorio.get());

        // -------------------------------------------------------
        // Ejercicio 1.2: Ordenación con Comparator
        // -------------------------------------------------------
        System.out.println("\n--- Ejercicio 1.2: Ordenación con Comparator ---");

        List<String> textos = Arrays.asList("Banana", "Kiwi", "Manzana", "Uva", "Naranja");
        System.out.println("Antes de ordenar: " + textos);

        textos.sort((a, b) -> a.length() - b.length());
        System.out.println("Ordenados por longitud: " + textos);

        // -------------------------------------------------------
        // Ejercicio 1.3: Variantes Primitivas
        // -------------------------------------------------------
        System.out.println("\n--- Ejercicio 1.3: Variantes Primitivas ---");

        // ToIntFunction en lugar de Function<String, Integer>
        ToIntFunction<String> longitudPrimitiva = s -> s.length();
        System.out.println("Longitud de 'Java' (ToIntFunction): " + longitudPrimitiva.applyAsInt("Java"));

        // IntPredicate en lugar de Predicate<Integer>
        IntPredicate esParPrimitivo = n -> n % 2 == 0;
        System.out.println("¿10 es par? (IntPredicate): " + esParPrimitivo.test(10));
        System.out.println("¿13 es par? (IntPredicate): " + esParPrimitivo.test(13));
    }
}
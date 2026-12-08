import java.util.*;

/**
 * Detailed comparison between:
 * 1. numbers.stream().forEach()   - Stream API forEach (terminal operation)
 * 2. numbers.forEach()             - Direct Collection forEach (Iterable interface)
 * 3. numbers.stream()              - Stream creation (intermediate operation)
 */
public class ForEachComparison {

    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(10, 20, 30, 40, 50);

        System.out.println("=== COMPARISON: forEach vs stream.forEach() vs stream ===\n");

        // ============================================================================
        // 1. numbers.forEach() - Direct Collection forEach
        // ============================================================================
        System.out.println("1. DIRECT forEach() on Collection (Iterable):");
        System.out.println("   Code: numbers.forEach(num -> System.out.println(num));");
        System.out.println("   Output:");
        numbers.forEach(num -> System.out.print("   " + num + " "));
        System.out.println("\n");

        // ============================================================================
        // 2. numbers.stream().forEach() - Stream API forEach
        // ============================================================================
        System.out.println("2. Stream API forEach() (Terminal Operation):");
        System.out.println("   Code: numbers.stream().forEach(num -> System.out.println(num));");
        System.out.println("   Output:");
        numbers.stream().forEach(num -> System.out.print("   " + num + " "));
        System.out.println("\n");

        // ============================================================================
        // 3. numbers.stream() - Stream Creation (No Terminal Operation)
        // ============================================================================
        System.out.println("3. numbers.stream() - Stream Creation (INCOMPLETE):");
        System.out.println("   Code: numbers.stream();");
        System.out.println("   Output: Creates stream object but does NOTHING");
        numbers.stream(); // This does nothing - stream is created but not consumed
        System.out.println("   (No values printed because no terminal operation)");
        System.out.println();

        // ============================================================================
        // KEY DIFFERENCES TABLE
        // ============================================================================
        System.out.println("=== KEY DIFFERENCES ===\n");

        System.out.println("┌─────────────────────────┬─────────────────────┬──────────────────┬──────────────────┐");
        System.out.println("│ Feature                 │ numbers.forEach()   │ stream.forEach() │ stream()         │");
        System.out.println("├─────────────────────────┼─────────────────────┼──────────────────┼──────────────────┤");
        System.out.println("│ API Origin              │ Iterable Interface  │ Stream API       │ Collection API   │");
        System.out.println("│ Introduced              │ Java 8              │ Java 8           │ Java 8           │");
        System.out.println("│ Terminal Operation      │ YES                 │ YES              │ NO (intermediate)│");
        System.out.println("│ Can Chain Operations    │ NO                  │ YES (before it)  │ YES              │");
        System.out.println("│ Requires Stream         │ NO                  │ YES              │ YES              │");
        System.out.println("│ Performance (Small)     │ Slightly faster     │ Slightly slower  │ N/A              │");
        System.out.println("│ Performance (Large)     │ Similar             │ Similar          │ N/A              │");
        System.out.println("│ Order Guaranteed        │ YES                 │ YES (unless ∥)   │ N/A              │");
        System.out.println("│ Can Parallelize         │ NO                  │ YES (parallel()) │ N/A              │");
        System.out.println("│ Modifies Original       │ Can modify          │ Can modify       │ N/A              │");
        System.out.println("└─────────────────────────┴─────────────────────┴──────────────────┴──────────────────┘\n");

        // ============================================================================
        // PRACTICAL EXAMPLES
        // ============================================================================
        System.out.println("=== PRACTICAL USAGE EXAMPLES ===\n");

        // Example 1: Chaining operations (ONLY possible with stream)
        System.out.println("Example 1: Filter and print (Chaining required):");
        System.out.println("   ✗ numbers.forEach() - CANNOT chain filter before it");
        System.out.println("   ✓ numbers.stream().filter(n -> n > 25).forEach(System.out::println);");
        System.out.println("   Output: ");
        numbers.stream().filter(n -> n > 25).forEach(num -> System.out.print("   " + num + " "));
        System.out.println("\n");

        // Example 2: Direct iteration without filtering
        System.out.println("Example 2: Simple iteration without filtering:");
        System.out.println("   ✓ numbers.forEach(System.out::println);  - More concise");
        System.out.println("   ✓ numbers.stream().forEach(System.out::println);  - Also works");
        System.out.println("   Both produce same result, forEach() is slightly more efficient here");
        System.out.println();

        // Example 3: Parallel processing (ONLY with stream)
        System.out.println("Example 3: Parallel execution:");
        System.out.println("   ✗ numbers.forEach() - NOT parallel");
        System.out.println("   ✓ numbers.parallelStream().forEach(System.out::println);  - Can parallelize");
        System.out.println("   Output (may print in any order):");
        numbers.parallelStream().forEach(num -> System.out.print("   " + num + " "));
        System.out.println("\n");

        // Example 4: Stream is lazy - nothing happens without terminal operation
        System.out.println("Example 4: Stream is Lazy (needs terminal operation):");
        System.out.println("   Code: numbers.stream().filter(n -> n > 25);");
        System.out.println("   Result: NOTHING HAPPENS - stream not consumed");
        System.out.println("   Output: ");
        numbers.stream().filter(n -> {
            System.out.println("   [Filter evaluated for: " + n + "]");
            return n > 25;
        }); // No terminal operation - filter never runs!
        System.out.println("   (No output above because forEach/collect is missing)\n");

        // ============================================================================
        // WHEN TO USE WHAT
        // ============================================================================
        System.out.println("=== WHEN TO USE WHAT ===\n");

        System.out.println("Use numbers.forEach():");
        System.out.println("  • Simple iteration without intermediate operations");
        System.out.println("  • Performance-critical code with small to medium collections");
        System.out.println("  • When readability is priority\n");

        System.out.println("Use numbers.stream().forEach():");
        System.out.println("  • Chaining multiple operations (filter, map, etc.)");
        System.out.println("  • Part of a larger stream pipeline");
        System.out.println("  • When you need parallelization (parallelStream)");
        System.out.println("  • Functional programming style\n");

        System.out.println("Use numbers.stream() (without forEach):");
        System.out.println("  • NEVER use alone - always terminate with operation");
        System.out.println("  • Use with collect(), reduce(), count(), findFirst() etc.");
        System.out.println("  • Examples: stream().collect(), stream().count(), stream().reduce()\n");

        // ============================================================================
        // CODE EXAMPLES SIDE BY SIDE
        // ============================================================================
        System.out.println("=== CODE EXAMPLES COMPARISON ===\n");

        System.out.println("Scenario 1: Print all elements");
        System.out.println("─────────────────────────────");
        System.out.println("numbers.forEach(System.out::println);");
        System.out.println("numbers.stream().forEach(System.out::println);");
        System.out.println("→ Both work identically. forEach() is simpler.\n");

        System.out.println("Scenario 2: Filter and print");
        System.out.println("───────────────────────────");
        System.out.println("✗ numbers.forEach() cannot filter");
        System.out.println("✓ numbers.stream().filter(n -> n > 25).forEach(System.out::println);\n");

        System.out.println("Scenario 3: Transform and collect");
        System.out.println("─────────────────────────────────");
        System.out.println("✗ numbers.forEach() cannot collect results");
        System.out.println("✓ List<Integer> doubled = numbers.stream()");
        System.out.println("    .map(n -> n * 2)");
        System.out.println("    .collect(Collectors.toList());\n");

        System.out.println("Scenario 4: Parallel processing");
        System.out.println("───────────────────────────────");
        System.out.println("✗ numbers.forEach() cannot parallelize");
        System.out.println("✓ numbers.parallelStream().forEach(System.out::println);\n");

        System.out.println("Scenario 5: Get count");
        System.out.println("────────────────────");
        System.out.println("✗ numbers.forEach() cannot return values");
        System.out.println("✓ long count = numbers.stream().count();\n");

        // ============================================================================
        // PERFORMANCE COMPARISON
        // ============================================================================
        System.out.println("=== PERFORMANCE NOTES ===\n");

        System.out.println("forEach() Performance:");
        System.out.println("  • Direct iteration method");
        System.out.println("  • No stream overhead");
        System.out.println("  • Slightly faster for simple loops");
        System.out.println("  • Limited functionality\n");

        System.out.println("stream().forEach() Performance:");
        System.out.println("  • Creates stream wrapper");
        System.out.println("  • Minimal overhead on modern JVMs");
        System.out.println("  • Same speed as forEach() in benchmarks");
        System.out.println("  • More functionality\n");

        System.out.println("stream().parallelStream() Performance:");
        System.out.println("  • Additional overhead for thread coordination");
        System.out.println("  • Faster only for LARGE collections (100k+ elements)");
        System.out.println("  • Slower for small collections due to overhead\n");

        // ============================================================================
        // REAL WORLD EXAMPLE
        // ============================================================================
        System.out.println("=== REAL WORLD EXAMPLE ===\n");

        List<String> names = Arrays.asList("Alice", "Bob", "Charlie", "David", "Eve");

        System.out.println("Task: Print names with length > 3, in uppercase, sorted\n");

        System.out.println("Using forEach():");
        System.out.println("✗ Cannot do this easily with forEach()\n");

        System.out.println("Using stream():");
        System.out.println("✓ Result:");
        List<String> result = names.stream()
                .filter(name -> name.length() > 3)
                .map(String::toUpperCase)
                .sorted()
                .collect(java.util.stream.Collectors.toList());
        System.out.println("   " + result + "\n");

        System.out.println("Task: Just print all names");
        System.out.println("Using forEach() (simpler):");
        System.out.println("✓ Result:");
        names.forEach(name -> System.out.print("   " + name + " "));
        System.out.println("\n");
    }
}


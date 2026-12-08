import java.util.*;
import java.util.stream.Collectors;

/**
 * Java 8 Stream Operations Examples on HashMap
 */
    public class HashMapStreamExample {

    public static void main(String[] args) {
        // Create a sample HashMap
        Map<String, Integer> productSales = new HashMap<>();
        productSales.put("Laptop", 50000);
        productSales.put("Mouse", 500);
        productSales.put("Keyboard", 2000);
        productSales.put("Monitor", 15000);
        productSales.put("Headphones", 3000);

        System.out.println("Original HashMap: " + productSales);
        System.out.println("\n=== STREAM OPERATIONS EXAMPLES ===\n");

        // 1. FILTER - Get entries with value > 5000
        System.out.println("1. FILTER - Products with price > 5000:");
        List<Map.Entry<String, Integer>> filteredProducts = productSales.entrySet().stream()
                .filter(entry -> entry.getValue() > 5000)
                .collect(Collectors.toList());
        System.out.println("   " + filteredProducts);
        //filteredProducts.stream().forEach(entry -> System.out.println(entry.getKey() + " : " + entry.getValue()));

        // 2. MAP - Get only the keys
        System.out.println("\n2. MAP - Get only product names:");
        List<String> uppercaseKeys = productSales.keySet().stream()
                .map(String::toUpperCase)
                .collect(Collectors.toList());
        System.out.println("   " + uppercaseKeys);

        List<Integer> collect = productSales.values().
                                            stream()
                                            .map(Integer::reverse).collect(Collectors.toList());

        // 3. MAP - Transform values (apply discount of 10%)
        System.out.println("\n3. MAP - Apply 10% discount to all prices:");
        Map<String, Double> discountedPrices = productSales.entrySet().stream()
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        entry -> entry.getValue() * 0.9
                ));
        System.out.println("   " + discountedPrices);

        // 4. COLLECT - Collect filtered results into a new Map
        System.out.println("\n4. COLLECT - Create Map with expensive products (>= 2000):");
        Map<String, Integer> expensiveProducts = productSales.entrySet().stream()
                .filter(entry -> entry.getValue() >= 2000)
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
        System.out.println("   " + expensiveProducts);

        // 5. COLLECT - Collect values into a List
        System.out.println("\n5. COLLECT - Get all prices as sorted List:");
        List<Integer> sortedPrices = productSales.values().stream()
                .sorted()
                .collect(Collectors.toList());
        System.out.println("   " + sortedPrices);

        // 6. SORTED - Sort HashMap by values
        System.out.println("\n6. SORTED - HashMap sorted by price (ascending):");
        Map<String, Integer> sortedAscending = productSales.entrySet().stream()
                .sorted(Map.Entry.comparingByValue())
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (e1, e2) -> e1,
                        LinkedHashMap::new
                ));
        System.out.println("   " + sortedAscending);

        // 7. SORTED - Sort HashMap by values (descending)
        System.out.println("\n7. SORTED - HashMap sorted by price (descending):");
        Map<String, Integer> sortedDescending = productSales.entrySet().stream()
                .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (e1, e2) -> e1,
                        LinkedHashMap::new
                ));
        System.out.println("   " + sortedDescending);

        // 7A. SORTED - Sort HashMap by keys (ascending)
        System.out.println("\n7A. SORTED - HashMap sorted by keys (ascending):");
        Map<String, Integer> sortedByKeyAscending = productSales.entrySet().stream()
                .sorted(Map.Entry.comparingByKey())
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (e1, e2) -> e1,
                        LinkedHashMap::new
                ));
        System.out.println("   " + sortedByKeyAscending);

        // 7B. SORTED - Sort HashMap by keys (descending)
        System.out.println("\n7B. SORTED - HashMap sorted by keys (descending):");
        Map<String, Integer> sortedByKeyDescending = productSales.entrySet().stream()
                .sorted(Map.Entry.comparingByKey(Comparator.reverseOrder()))
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (e1, e2) -> e1,
                        LinkedHashMap::new
                ));
        System.out.println("   " + sortedByKeyDescending);

        // 8. REDUCE - Sum all prices
        System.out.println("\n8. REDUCE - Total sum of all prices:");
        int totalPrice = productSales.values().stream()
                .reduce(0, Integer::sum);
        System.out.println("   Total: " + totalPrice);

        // 9. FOREACH - Print all entries with formatting
        System.out.println("\n9. FOREACH - Custom formatted output:");
        List<String> formattedOutput = productSales.entrySet().stream()
                .map(entry -> String.format("%-15s Rs. %,d", entry.getKey(), entry.getValue()))
                .collect(Collectors.toList());
        formattedOutput.forEach(System.out::println);

        // 10. GROUPING - Group by price range
        System.out.println("\n10. GROUPING - Group products by price range:");
        Map<String, List<String>> groupedByRange = productSales.entrySet().stream()
                .collect(Collectors.groupingBy(
                        entry -> entry.getValue() < 1000 ? "Budget" : 
                                entry.getValue() < 10000 ? "Mid-Range" : "Premium",
                        Collectors.mapping(Map.Entry::getKey, Collectors.toList())
                ));
        System.out.println("   " + groupedByRange);

        // 11. FILTER + MAP + COLLECT - Complex operation
        System.out.println("\n11. FILTER+MAP+COLLECT - Names of products costing between 1000-15000:");
        List<String> filtered = productSales.entrySet().stream()
                .filter(entry -> entry.getValue() >= 1000 && entry.getValue() <= 15000)
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());
        System.out.println("   " + filtered);

        // 12. COUNT - Count entries matching criteria
        System.out.println("\n12. COUNT - Number of products under Rs. 5000:");
        long count = productSales.entrySet().stream()
                .filter(entry -> entry.getValue() < 5000)
                .count();
        System.out.println("   Count: " + count);

        // 13. MIN/MAX - Find minimum and maximum values
        System.out.println("\n13. MIN/MAX - Most and least expensive products:");
        Optional<Map.Entry<String, Integer>> cheapest = productSales.entrySet().stream()
                .min(Map.Entry.comparingByValue());
        Optional<Map.Entry<String, Integer>> mostExpensive = productSales.entrySet().stream()
                .max(Map.Entry.comparingByValue());
        System.out.println("   Cheapest: " + cheapest);
        System.out.println("   Most Expensive: " + mostExpensive);

        // 14. FLATMAP - Example with nested operations
        System.out.println("\n14. ANY/ALL MATCH - Check conditions:");
        boolean anyExpensive = productSales.values().stream().anyMatch(price -> price > 40000);
        boolean allPositive = productSales.values().stream().allMatch(price -> price > 0);
        System.out.println("   Any product > 40000? " + anyExpensive);
        System.out.println("   All prices positive? " + allPositive);

        // 15. CUSTOM STREAM OPERATIONS
        System.out.println("\n15. CUSTOM - Map with price doubled and filter by key length:");
        List<Map.Entry<String, Integer>> customResult = productSales.entrySet().stream()
                .filter(entry -> entry.getKey().length() > 5)
                .map(entry -> new AbstractMap.SimpleEntry<>(entry.getKey(), entry.getValue() * 2))
                .collect(Collectors.toList());
        System.out.println("   " + customResult);
    }
}


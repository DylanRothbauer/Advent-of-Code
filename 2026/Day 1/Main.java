import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello, World!");
        List<String> lines = null;

        try {
            lines = Files.readAllLines(Path.of("2026\\Day 1\\input.txt"));
        } catch (IOException e) {
            e.printStackTrace();
        }
        
        HashMap<Integer, Integer> mapDescending = new HashMap<>(lines.size());
        HashMap<Integer, Integer> mapAscending = new HashMap<>(lines.size());
        for (String line : lines) {
            int number = Integer.parseInt(line);
            mapDescending.put(number, mapDescending.getOrDefault(number, 0) + 1);
            mapAscending.put(number, mapAscending.getOrDefault(number, 0) + 1);
        }

        // Sort the map by value in descending order
        mapDescending.entrySet().stream()
                .sorted((e1, e2) -> e2.getValue().compareTo(e1.getValue()));
                //.forEach(entry -> System.out.println(entry.getKey() + ": " + entry.getValue()));

        // Sort the map by value in ascending order
        mapAscending.entrySet().stream()
                .sorted((e1, e2) -> e1.getValue().compareTo(e2.getValue()))
                .forEach(entry -> System.out.println(entry.getKey() + ": " + entry.getValue()));

        // Get the top 3 most frequent numbers
        System.out.println("\nTop 3 most frequent numbers:");
        List<Integer> topThree = getTopNFrequentNumbers(mapDescending, 3);
        System.out.println("Top 3: " + topThree);

        // Multiply and print out
        int product = 1;
        for (int i = 0; i < 3; i++) {
            product *= topThree.get(i);
        }
        System.out.println("Product of top 3: " + product);

        // Part 2: Get the top 3 least frequent numbers
        System.out.println("\nTop 3 least frequent numbers:");
        List<Integer> leastThree = getTopNLeastFrequentNumbers(mapAscending, 3);
        System.out.println("Least 3: " + leastThree);
        // Multiply and print out
        int productLeast = 1;
        for (int i = 0; i < 3; i++) {
            productLeast *= leastThree.get(i);
        }
        System.out.println("Product of least 3: " + productLeast);

    }

    // Get the top N most frequent numbers from the map
    public static List<Integer> getTopNFrequentNumbers(HashMap<Integer, Integer> map, int n) {
        return map.entrySet().stream()
                .sorted((e1, e2) -> e2.getValue().compareTo(e1.getValue()))
                .limit(n)
                .map(entry -> entry.getKey())
                .collect(Collectors.toList());
    }

    // Get the top N least frequent numbers from the map
    public static List<Integer> getTopNLeastFrequentNumbers(HashMap<Integer, Integer> map, int n) {
        return map.entrySet().stream()
                .sorted((e1, e2) -> e1.getValue().compareTo(e2.getValue()))
                .limit(n)
                .map(entry -> entry.getKey())
                .collect(Collectors.toList());
    }
}
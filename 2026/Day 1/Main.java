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
        
        HashMap<Integer, Integer> map = new HashMap<>(lines.size());
        for (String line : lines) {
            int number = Integer.parseInt(line);
            map.put(number, map.getOrDefault(number, 0) + 1);
        }

        // Sort the map by value in descending order
        map.entrySet().stream()
                .sorted((e1, e2) -> e2.getValue().compareTo(e1.getValue()))
                .forEach(entry -> System.out.println(entry.getKey() + ": " + entry.getValue()));

        // Get the top 3 most frequent numbers
        System.out.println("\nTop 3 most frequent numbers:");
        List<Integer> topThree = getTopNFrequentNumbers(map, 3);
        System.out.println("Top 3: " + topThree);

        // Multiply and print out
        int product = 1;
        for (int i = 0; i < 3; i++) {
            product *= topThree.get(i);
        }
        System.out.println("Product of top 3: " + product);

    }

    // Get the top N most frequent numbers from the map
    public static List<Integer> getTopNFrequentNumbers(HashMap<Integer, Integer> map, int n) {
        return map.entrySet().stream()
                .sorted((e1, e2) -> e2.getValue().compareTo(e1.getValue()))
                .limit(n)
                .map(entry -> entry.getKey())
                .collect(Collectors.toList());
    }
}
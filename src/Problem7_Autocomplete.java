import java.util.*;

public class Problem7_Autocomplete {

    // query -> frequency
    static HashMap<String, Integer> searchMap = new HashMap<>();

    public static void main(String[] args) {

        // Preload data
        addQuery("java tutorial");
        addQuery("java tutorial");
        addQuery("javascript basics");
        addQuery("java download");
        addQuery("java download");
        addQuery("java download");
        addQuery("python tutorial");

        // Search prefix
        search("jav");

        // Update frequency
        addQuery("java tutorial");

        System.out.println("\nAfter updating frequency:");
        search("jav");
    }

    // Add or update query
    public static void addQuery(String query) {
        searchMap.put(query, searchMap.getOrDefault(query, 0) + 1);
    }

    // Search suggestions
    public static void search(String prefix) {

        List<Map.Entry<String, Integer>> results = new ArrayList<>();

        // Filter by prefix
        for (Map.Entry<String, Integer> entry : searchMap.entrySet()) {
            if (entry.getKey().startsWith(prefix)) {
                results.add(entry);
            }
        }

        // Sort by frequency (descending)
        results.sort((a, b) -> b.getValue() - a.getValue());

        System.out.println("\nSuggestions for \"" + prefix + "\":");

        int limit = Math.min(3, results.size());

        for (int i = 0; i < limit; i++) {
            System.out.println(results.get(i).getKey() + " (" + results.get(i).getValue() + ")");
        }
    }
}
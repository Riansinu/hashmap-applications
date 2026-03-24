import java.util.*;

public class Problem5_AnalyticsDashboard {

    // page -> visit count
    static HashMap<String, Integer> pageViews = new HashMap<>();

    // page -> unique users
    static HashMap<String, Set<String>> uniqueVisitors = new HashMap<>();

    // source -> count
    static HashMap<String, Integer> trafficSources = new HashMap<>();

    public static void main(String[] args) {

        // Simulate events
        processEvent("/article/news", "user1", "google");
        processEvent("/article/news", "user2", "facebook");
        processEvent("/sports/match", "user1", "google");
        processEvent("/article/news", "user1", "direct"); // repeat user
        processEvent("/sports/match", "user3", "google");

        // Display dashboard
        getDashboard();
    }

    // Process event
    public static void processEvent(String url, String userId, String source) {

        // Update page views
        pageViews.put(url, pageViews.getOrDefault(url, 0) + 1);

        // Update unique visitors
        uniqueVisitors.putIfAbsent(url, new HashSet<>());
        uniqueVisitors.get(url).add(userId);

        // Update traffic source
        trafficSources.put(source, trafficSources.getOrDefault(source, 0) + 1);
    }

    // Display dashboard
    public static void getDashboard() {

        System.out.println("\nTop Pages:");

        // Sort pages by views
        List<Map.Entry<String, Integer>> list = new ArrayList<>(pageViews.entrySet());
        list.sort((a, b) -> b.getValue() - a.getValue());

        for (Map.Entry<String, Integer> entry : list) {
            String page = entry.getKey();
            int views = entry.getValue();
            int unique = uniqueVisitors.get(page).size();

            System.out.println(page + " - " + views + " views (" + unique + " unique)");
        }

        System.out.println("\nTraffic Sources:");

        int total = trafficSources.values().stream().mapToInt(Integer::intValue).sum();

        for (Map.Entry<String, Integer> entry : trafficSources.entrySet()) {
            double percent = (entry.getValue() * 100.0) / total;
            System.out.println(entry.getKey() + ": " + String.format("%.2f", percent) + "%");
        }
    }
}
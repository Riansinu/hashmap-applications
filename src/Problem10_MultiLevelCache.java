import java.util.*;

public class Problem10_MultiLevelCache {

    // L1 Cache (LRU using LinkedHashMap)
    static LinkedHashMap<String, String> L1 = new LinkedHashMap<>(5, 0.75f, true) {
        protected boolean removeEldestEntry(Map.Entry<String, String> eldest) {
            return size() > 3; // max size
        }
    };

    // L2 Cache
    static HashMap<String, String> L2 = new HashMap<>();

    public static void main(String[] args) {

        // Preload L2 (simulating SSD cache)
        L2.put("video1", "Data1");
        L2.put("video2", "Data2");

        // Access videos
        getVideo("video1"); // L2 hit → move to L1
        getVideo("video1"); // L1 hit
        getVideo("video3"); // L3 (DB) hit
        getVideo("video3"); // L1 hit
    }

    public static String getVideo(String videoId) {

        // L1 Check
        if (L1.containsKey(videoId)) {
            System.out.println(videoId + " → L1 HIT (fast)");
            return L1.get(videoId);
        }

        // L2 Check
        if (L2.containsKey(videoId)) {
            System.out.println(videoId + " → L2 HIT (medium)");

            String data = L2.get(videoId);

            // Promote to L1
            L1.put(videoId, data);

            return data;
        }

        // L3 (Database)
        System.out.println(videoId + " → L3 HIT (slow)");

        String data = fetchFromDB(videoId);

        // Store in L2
        L2.put(videoId, data);

        return data;
    }

    // Simulate DB fetch
    public static String fetchFromDB(String videoId) {
        return "Data_of_" + videoId;
    }
}
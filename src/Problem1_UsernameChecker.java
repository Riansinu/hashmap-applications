import java.util.*;

public class Problem1_UsernameChecker {

    public static void main(String[] args) {

        // username -> userId
        HashMap<String, Integer> users = new HashMap<>();

        // username -> attempt count
        HashMap<String, Integer> attempts = new HashMap<>();

        // Pre-existing users
        users.put("john_doe", 101);
        users.put("admin", 102);
        users.put("user123", 103);

        // Test cases
        checkAvailability("john_doe", users, attempts);
        checkAvailability("jane_smith", users, attempts);

        suggestAlternatives("john_doe", users);

        System.out.println("\nMost attempted username: " + getMostAttempted(attempts));
    }

    // Check availability
    public static boolean checkAvailability(String username,
                                            HashMap<String, Integer> users,
                                            HashMap<String, Integer> attempts) {

        // Track attempts
        attempts.put(username, attempts.getOrDefault(username, 0) + 1);

        if (users.containsKey(username)) {
            System.out.println(username + " → Not Available");
            return false;
        } else {
            System.out.println(username + " → Available");
            return true;
        }
    }

    // Suggest alternatives
    public static void suggestAlternatives(String username,
                                           HashMap<String, Integer> users) {

        System.out.println("\nSuggestions for " + username + ":");

        for (int i = 1; i <= 3; i++) {
            String suggestion = username + i;
            if (!users.containsKey(suggestion)) {
                System.out.println(suggestion);
            }
        }

        String dotVersion = username.replace("_", ".");
        if (!users.containsKey(dotVersion)) {
            System.out.println(dotVersion);
        }
    }

    // Get most attempted username
    public static String getMostAttempted(HashMap<String, Integer> attempts) {

        String maxUser = "";
        int maxCount = 0;

        for (Map.Entry<String, Integer> entry : attempts.entrySet()) {
            if (entry.getValue() > maxCount) {
                maxCount = entry.getValue();
                maxUser = entry.getKey();
            }
        }

        return maxUser + " (" + maxCount + " attempts)";
    }
}
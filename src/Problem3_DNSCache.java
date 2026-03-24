import java.util.*;

public class Problem3_DNSCache {

    // Entry class
    static class DNSEntry {
        String ip;
        long expiryTime;

        DNSEntry(String ip, long ttlMillis) {
            this.ip = ip;
            this.expiryTime = System.currentTimeMillis() + ttlMillis;
        }
    }

    static HashMap<String, DNSEntry> cache = new HashMap<>();

    static int hits = 0;
    static int misses = 0;

    public static void main(String[] args) throws InterruptedException {

        // First lookup (MISS)
        resolve("google.com");

        // Second lookup (HIT)
        resolve("google.com");

        // Wait for expiry (simulate TTL)
        Thread.sleep(3000);

        // After expiry (MISS again)
        resolve("google.com");

        // Stats
        printStats();
    }

    // Resolve domain
    public static String resolve(String domain) {

        long now = System.currentTimeMillis();

        if (cache.containsKey(domain)) {
            DNSEntry entry = cache.get(domain);

            if (entry.expiryTime > now) {
                hits++;
                System.out.println(domain + " → Cache HIT → " + entry.ip);
                return entry.ip;
            } else {
                // expired
                cache.remove(domain);
                System.out.println(domain + " → Cache EXPIRED");
            }
        }

        // Cache MISS
        misses++;
        String newIP = queryDNS(domain);

        // TTL = 2 seconds (for demo)
        cache.put(domain, new DNSEntry(newIP, 2000));

        System.out.println(domain + " → Cache MISS → " + newIP);

        return newIP;
    }

    // Simulate DNS lookup
    public static String queryDNS(String domain) {
        return "172.217.14." + new Random().nextInt(100);
    }

    // Print stats
    public static void printStats() {
        int total = hits + misses;
        double hitRate = (total == 0) ? 0 : (hits * 100.0 / total);

        System.out.println("\nCache Stats:");
        System.out.println("Hits: " + hits);
        System.out.println("Misses: " + misses);
        System.out.println("Hit Rate: " + hitRate + "%");
    }
}
import java.util.*;

public class Problem6_RateLimiter {

    // Token Bucket class
    static class TokenBucket {
        int tokens;
        int maxTokens;
        long lastRefillTime;
        int refillRate; // tokens per second

        TokenBucket(int maxTokens, int refillRate) {
            this.maxTokens = maxTokens;
            this.tokens = maxTokens;
            this.refillRate = refillRate;
            this.lastRefillTime = System.currentTimeMillis();
        }
    }

    // clientId -> TokenBucket
    static HashMap<String, TokenBucket> clients = new HashMap<>();

    public static void main(String[] args) throws InterruptedException {

        String client = "abc123";

        // Simulate requests
        for (int i = 0; i < 7; i++) {
            checkRateLimit(client);
            Thread.sleep(300); // simulate time gap
        }
    }

    public static void checkRateLimit(String clientId) {

        clients.putIfAbsent(clientId, new TokenBucket(5, 1)); // max 5 tokens, refill 1/sec
        TokenBucket bucket = clients.get(clientId);

        refillTokens(bucket);

        if (bucket.tokens > 0) {
            bucket.tokens--;
            System.out.println("Allowed → Remaining tokens: " + bucket.tokens);
        } else {
            System.out.println("Denied → Rate limit exceeded");
        }
    }

    // Refill tokens based on time
    public static void refillTokens(TokenBucket bucket) {

        long now = System.currentTimeMillis();
        long elapsed = (now - bucket.lastRefillTime) / 1000;

        if (elapsed > 0) {
            int tokensToAdd = (int) (elapsed * bucket.refillRate);
            bucket.tokens = Math.min(bucket.maxTokens, bucket.tokens + tokensToAdd);
            bucket.lastRefillTime = now;
        }
    }
}

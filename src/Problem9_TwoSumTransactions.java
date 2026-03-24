import java.util.*;

public class Problem9_TwoSumTransactions {

    static class Transaction {
        int id;
        int amount;
        String merchant;

        Transaction(int id, int amount, String merchant) {
            this.id = id;
            this.amount = amount;
            this.merchant = merchant;
        }
    }

    public static void main(String[] args) {

        List<Transaction> transactions = new ArrayList<>();

        transactions.add(new Transaction(1, 500, "StoreA"));
        transactions.add(new Transaction(2, 300, "StoreB"));
        transactions.add(new Transaction(3, 200, "StoreC"));
        transactions.add(new Transaction(4, 500, "StoreA")); // duplicate case

        findTwoSum(transactions, 500);

        detectDuplicates(transactions);
    }

    // 🔹 Two Sum
    public static void findTwoSum(List<Transaction> transactions, int target) {

        HashMap<Integer, Transaction> map = new HashMap<>();

        System.out.println("\nTwo-Sum Results:");

        for (Transaction t : transactions) {

            int complement = target - t.amount;

            if (map.containsKey(complement)) {
                Transaction other = map.get(complement);
                System.out.println("Pair Found → (" + other.id + ", " + t.id + ")");
            }

            map.put(t.amount, t);
        }
    }

    // 🔹 Duplicate Detection
    public static void detectDuplicates(List<Transaction> transactions) {

        HashMap<String, List<Transaction>> map = new HashMap<>();

        for (Transaction t : transactions) {
            String key = t.amount + "-" + t.merchant;

            map.putIfAbsent(key, new ArrayList<>());
            map.get(key).add(t);
        }

        System.out.println("\nDuplicate Transactions:");

        for (Map.Entry<String, List<Transaction>> entry : map.entrySet()) {
            if (entry.getValue().size() > 1) {
                System.out.println("Duplicate → " + entry.getKey());
            }
        }
    }
}
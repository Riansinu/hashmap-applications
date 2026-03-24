import java.util.*;

public class Problem4_PlagiarismDetector {

    public static void main(String[] args) {

        String doc1 = "this is a sample document for plagiarism detection";
        String doc2 = "this is a sample text for plagiarism checking system";

        int n = 3; // 3-grams

        Set<String> ngrams1 = generateNGrams(doc1, n);
        Set<String> ngrams2 = generateNGrams(doc2, n);

        // Find matches
        Set<String> intersection = new HashSet<>(ngrams1);
        intersection.retainAll(ngrams2);

        // Calculate similarity
        double similarity = (intersection.size() * 100.0) / ngrams1.size();

        System.out.println("N-grams in Doc1: " + ngrams1.size());
        System.out.println("N-grams in Doc2: " + ngrams2.size());
        System.out.println("Matching N-grams: " + intersection.size());
        System.out.println("Similarity: " + similarity + "%");

        if (similarity > 50) {
            System.out.println("⚠️ PLAGIARISM DETECTED");
        } else {
            System.out.println("No significant plagiarism");
        }
    }

    // Generate n-grams
    public static Set<String> generateNGrams(String text, int n) {

        String[] words = text.split(" ");
        Set<String> ngrams = new HashSet<>();

        for (int i = 0; i <= words.length - n; i++) {
            StringBuilder gram = new StringBuilder();

            for (int j = 0; j < n; j++) {
                gram.append(words[i + j]).append(" ");
            }

            ngrams.add(gram.toString().trim());
        }

        return ngrams;
    }
}
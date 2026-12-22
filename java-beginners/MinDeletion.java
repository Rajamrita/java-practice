
import java.util.Arrays;

public class MinDeletion {

    public static int minDeletion(String s, int k) {

        int[] freq = new int[26];
        int distinct = 0;

        // Count frequency of each character
        for (char c : s.toCharArray()) {

            if (freq[c - 'a'] == 0) {
                distinct++;
            }

            freq[c - 'a']++;
        }

        // If distinct characters are already <= k
        if (distinct <= k) {
            return 0;
        }

        // Sort frequencies in ascending order
        Arrays.sort(freq);

        int toRemove = distinct - k;
        int deletions = 0;

        // Remove characters with smallest frequencies
        for (int count : freq) {

            if (count > 0) {

                deletions += count;
                toRemove--;

                if (toRemove == 0) {
                    break;
                }
            }
        }

        return deletions;
    }

    public static void main(String[] args) {

        String s = "aabbccc";
        int k = 2;

        System.out.println("Minimum Deletions: "
                + minDeletion(s, k));
    }
}

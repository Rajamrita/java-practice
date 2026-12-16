
public class LongestSubarray {

    public static int longestSubarray(int[] nums) {

        int n = nums.length;

        if (n <= 2) {
            return n;
        }

        int[] pref = new int[n];
        int[] suff = new int[n];

        pref[0] = 1;
        int ans = 1;

        // Prefix array
        for (int i = 1; i < n; i++) {

            if (nums[i - 1] <= nums[i]) {
                pref[i] = pref[i - 1] + 1;
            } else {
                pref[i] = 1;
            }

            ans = Math.max(ans, pref[i]);
        }

        // Suffix array
        suff[n - 1] = 1;

        for (int i = n - 2; i >= 0; i--) {

            if (nums[i] <= nums[i + 1]) {
                suff[i] = suff[i + 1] + 1;
            } else {
                suff[i] = 1;
            }

            ans = Math.max(ans, suff[i]);
        }

        // Replace first or last element
        ans = Math.max(ans, 1 + suff[1]);
        ans = Math.max(ans, pref[n - 2] + 1);

        // Replace a middle element
        for (int i = 1; i < n - 1; i++) {

            ans = Math.max(ans,
                Math.max(pref[i - 1] + 1, 1 + suff[i + 1]));

            if (nums[i - 1] <= nums[i + 1]) {
                ans = Math.max(ans,
                    pref[i - 1] + 1 + suff[i + 1]);
            }
        }

        return ans;
    }

    public static void main(String[] args) {

        int[] nums = {2, 3, 1, 4, 5};

        System.out.println("Longest Subarray: " +
            longestSubarray(nums));
    }
}
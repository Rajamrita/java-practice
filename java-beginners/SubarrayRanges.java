
import java.util.ArrayDeque;
import java.util.Deque;

public class SubarrayRanges {

    public static long subArrayRanges(int[] nums) {

        int n = nums.length;

        long sumMax = 0;
        long sumMin = 0;

        Deque<Integer> stack = new ArrayDeque<>();

        // Calculate contribution as minimum
        for (int i = 0; i <= n; i++) {

            int cur = (i == n) ? Integer.MIN_VALUE : nums[i];

            while (!stack.isEmpty() && nums[stack.peek()] >= cur) {

                int mid = stack.pop();

                int left = stack.isEmpty() ? -1 : stack.peek();
                int right = i;

                sumMin += (long) nums[mid]
                        * (mid - left) * (right - mid);
            }

            if (i < n) {
                stack.push(i);
            }
        }

        stack.clear();

        // Calculate contribution as maximum
        for (int i = 0; i <= n; i++) {

            int cur = (i == n) ? Integer.MAX_VALUE : nums[i];

            while (!stack.isEmpty() && nums[stack.peek()] <= cur) {

                int mid = stack.pop();

                int left = stack.isEmpty() ? -1 : stack.peek();
                int right = i;

                sumMax += (long) nums[mid]
                        * (mid - left) * (right - mid);
            }

            if (i < n) {
                stack.push(i);
            }
        }

        return sumMax - sumMin;
    }

    public static void main(String[] args) {

        int[] nums = {1, 2, 3};

        System.out.println("Sum of Subarray Ranges: "
                + subArrayRanges(nums));
    }
}

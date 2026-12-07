import java.util.Arrays;

public class TwoPointers {
    // Opposite ends. nums is sorted ascending and has at most one valid pair.
    // Returns {i, j} with i < j and nums[i] + nums[j] == target, or null if none.
    public int[] pairWithSum(int[] nums, int target) {
        // your code here
        return null;
    }

    // Same direction. nums is sorted ascending.
    // Removes duplicates in place, keeping the order, and returns how many
    // unique values are now at the start of nums.
    public int removeDuplicates(int[] nums) {
        // your code here
        return 0;
    }

    public static void main(String[] args) {
        TwoPointers t = new TwoPointers();
        checkPair(t, new int[]{1, 2, 3, 4, 6}, 6, new int[]{1, 3});
        checkPair(t, new int[]{2, 5, 9, 11}, 11, new int[]{0, 2});
        checkPair(t, new int[]{1, 3}, 4, new int[]{0, 1});
        checkPair(t, new int[]{-3, -1, 0, 2, 5}, 4, new int[]{1, 4});
        checkPair(t, new int[]{1, 2, 3}, 7, null);

        checkDedup(t, new int[]{1, 1, 2}, new int[]{1, 2});
        checkDedup(t, new int[]{0, 0, 1, 1, 1, 2, 2, 3, 3, 4}, new int[]{0, 1, 2, 3, 4});
        checkDedup(t, new int[]{1, 2, 3}, new int[]{1, 2, 3});
        checkDedup(t, new int[]{7}, new int[]{7});
        checkDedup(t, new int[]{}, new int[]{});
    }

    private static void checkPair(TwoPointers t, int[] nums, int target, int[] expected) {
        int[] result = t.pairWithSum(nums, target);
        String status = Arrays.equals(result, expected) ? "OK  " : "FAIL";
        System.out.printf("%s pairWithSum(%s, %d) = %s (expected %s)%n", status, Arrays.toString(nums), target, Arrays.toString(result), Arrays.toString(expected));
    }

    private static void checkDedup(TwoPointers t, int[] nums, int[] expected) {
        String input = Arrays.toString(nums);
        int[] copy = nums.clone();
        int k = t.removeDuplicates(copy);
        int[] result = Arrays.copyOf(copy, Math.max(0, Math.min(k, copy.length)));
        String status = k == expected.length && Arrays.equals(result, expected) ? "OK  " : "FAIL";
        System.out.printf("%s removeDuplicates(%s) = %d -> %s (expected %d -> %s)%n", status, input, k, Arrays.toString(result), expected.length, Arrays.toString(expected));
    }
}

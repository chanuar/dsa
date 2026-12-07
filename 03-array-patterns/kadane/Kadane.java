import java.util.Arrays;

public class Kadane {
    // nums is non-empty. Returns the largest sum of a contiguous subarray.
    public int maxSubarraySum(int[] nums) {
        // your code here
        return 0;
    }

    public static void main(String[] args) {
        Kadane k = new Kadane();
        check(k, new int[]{-2, 1, -3, 4, -1, 2, 1, -5, 4}, 6);
        check(k, new int[]{1}, 1);
        check(k, new int[]{5, 4, -1, 7, 8}, 23);
        check(k, new int[]{-3, -1, -2}, -1);
        check(k, new int[]{2, -1, 2, -1, 2}, 4);
        check(k, new int[]{-1, 3, -4, 5, -2}, 5);
    }

    private static void check(Kadane k, int[] nums, int expected) {
        int result = k.maxSubarraySum(nums);
        String status = result == expected ? "OK  " : "FAIL";
        System.out.printf("%s maxSubarraySum(%s) = %d (expected %d)%n", status, Arrays.toString(nums), result, expected);
    }
}

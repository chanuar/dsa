import java.util.Arrays;

public class PrefixSum {
    // Returns an array of length n + 1 where prefix[i] = nums[0] + ... + nums[i - 1].
    // prefix[0] = 0.
    public int[] buildPrefix(int[] nums) {
        // your code here
        return null;
    }

    // Returns nums[left] + ... + nums[right] (both inclusive) in O(1) using prefix.
    public int rangeSum(int[] prefix, int left, int right) {
        // your code here
        return 0;
    }

    public static void main(String[] args) {
        PrefixSum p = new PrefixSum();
        checkBuild(p, new int[]{3, 1, 4, 1, 5, 9}, new int[]{0, 3, 4, 8, 9, 14, 23});
        checkBuild(p, new int[]{5}, new int[]{0, 5});
        checkBuild(p, new int[]{}, new int[]{0});
        checkBuild(p, new int[]{-1, 2, -3}, new int[]{0, -1, 1, -2});

        // prefix of {3, 1, 4, 1, 5, 9}
        int[] prefix = {0, 3, 4, 8, 9, 14, 23};
        checkRange(p, prefix, 0, 2, 8);
        checkRange(p, prefix, 1, 3, 6);
        checkRange(p, prefix, 2, 2, 4);
        checkRange(p, prefix, 3, 5, 15);
        checkRange(p, prefix, 0, 5, 23);
    }

    private static void checkBuild(PrefixSum p, int[] nums, int[] expected) {
        int[] result = p.buildPrefix(nums);
        String status = Arrays.equals(result, expected) ? "OK  " : "FAIL";
        System.out.printf("%s buildPrefix(%s) = %s (expected %s)%n", status, Arrays.toString(nums), Arrays.toString(result), Arrays.toString(expected));
    }

    private static void checkRange(PrefixSum p, int[] prefix, int left, int right, int expected) {
        int result = p.rangeSum(prefix, left, right);
        String status = result == expected ? "OK  " : "FAIL";
        System.out.printf("%s rangeSum(%d, %d) = %d (expected %d)%n", status, left, right, result, expected);
    }
}

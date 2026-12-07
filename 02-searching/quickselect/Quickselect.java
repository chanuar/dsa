import java.util.Arrays;

public class Quickselect {
    // Returns the k-th smallest element (k = 1 is the minimum).
    // You may reorder nums.
    public int kthSmallest(int[] nums, int k) {
        // your code here
        return 0;
    }

    public static void main(String[] args) {
        Quickselect q = new Quickselect();
        check(q, new int[]{3, 2, 1, 5, 6, 4}, 2, 2);
        check(q, new int[]{3, 2, 1, 5, 6, 4}, 1, 1);
        check(q, new int[]{3, 2, 1, 5, 6, 4}, 6, 6);
        check(q, new int[]{3, 2, 3, 1, 2, 4, 5, 5, 6}, 4, 3);
        check(q, new int[]{7}, 1, 7);
        check(q, new int[]{-5, 10, -1, 0, 8}, 3, 0);
    }

    private static void check(Quickselect q, int[] nums, int k, int expected) {
        String input = Arrays.toString(nums);
        int result = q.kthSmallest(nums.clone(), k);
        String status = result == expected ? "OK  " : "FAIL";
        System.out.printf("%s kthSmallest(%s, %d) = %d (expected %d)%n", status, input, k, result, expected);
    }
}

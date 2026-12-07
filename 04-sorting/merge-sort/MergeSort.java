import java.util.Arrays;

public class MergeSort {
    // Sorts nums in ascending order, in place.
    // You can add helper methods.
    public void mergeSort(int[] nums) {
        // your code here
    }

    public static void main(String[] args) {
        MergeSort s = new MergeSort();
        check(s, new int[]{5, 2, 4, 6, 1, 3}, new int[]{1, 2, 3, 4, 5, 6});
        check(s, new int[]{3, 3, 1, 2, 1}, new int[]{1, 1, 2, 3, 3});
        check(s, new int[]{-1, 5, -3, 0}, new int[]{-3, -1, 0, 5});
        check(s, new int[]{5, 4, 3, 2, 1}, new int[]{1, 2, 3, 4, 5});
        check(s, new int[]{1, 2, 3}, new int[]{1, 2, 3});
        check(s, new int[]{1}, new int[]{1});
        check(s, new int[]{}, new int[]{});
    }

    private static void check(MergeSort s, int[] nums, int[] expected) {
        int[] result = nums.clone();
        s.mergeSort(result);
        String status = Arrays.equals(result, expected) ? "OK  " : "FAIL";
        System.out.printf("%s mergeSort(%s) = %s (expected %s)%n", status, Arrays.toString(nums), Arrays.toString(result), Arrays.toString(expected));
    }
}

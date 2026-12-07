import java.util.Arrays;

public class BinarySearch {
    // nums is sorted ascending with no duplicates.
    // Returns the index of target, or -1 if it is not there.
    public int search(int[] nums, int target) {
        // your code here
        return -1;
    }

    public static void main(String[] args) {
        BinarySearch b = new BinarySearch();
        check(b, new int[]{1, 3, 5, 7, 9}, 7, 3);
        check(b, new int[]{1, 3, 5, 7, 9}, 1, 0);
        check(b, new int[]{1, 3, 5, 7, 9}, 9, 4);
        check(b, new int[]{1, 3, 5, 7, 9}, 4, -1);
        check(b, new int[]{1, 3, 5, 7, 9}, 10, -1);
        check(b, new int[]{5}, 5, 0);
        check(b, new int[]{}, 5, -1);
        check(b, new int[]{-8, -2, 0, 4, 11, 20}, -2, 1);
    }

    private static void check(BinarySearch b, int[] nums, int target, int expected) {
        int result = b.search(nums, target);
        String status = result == expected ? "OK  " : "FAIL";
        System.out.printf("%s search(%s, %d) = %d (expected %d)%n", status, Arrays.toString(nums), target, result, expected);
    }
}

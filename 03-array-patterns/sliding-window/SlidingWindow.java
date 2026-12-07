import java.util.Arrays;

public class SlidingWindow {
    // Fixed-size window. 1 <= k <= nums.length.
    // Returns the largest sum of any k consecutive elements.
    public int maxSumOfSize(int[] nums, int k) {
        // your code here
        return 0;
    }

    // Variable-size window.
    // Returns the length of the longest substring with no repeated characters.
    public int longestUniqueSubstring(String s) {
        // your code here
        return 0;
    }

    public static void main(String[] args) {
        SlidingWindow w = new SlidingWindow();
        checkFixed(w, new int[]{2, 1, 5, 1, 3, 2}, 3, 9);
        checkFixed(w, new int[]{2, 3, 4, 1, 5}, 2, 7);
        checkFixed(w, new int[]{1, 2, 3, 4, 5}, 5, 15);
        checkFixed(w, new int[]{4}, 1, 4);
        checkFixed(w, new int[]{-1, -2, -3}, 2, -3);

        checkUnique(w, "abcabcbb", 3);
        checkUnique(w, "bbbbb", 1);
        checkUnique(w, "pwwkew", 3);
        checkUnique(w, "abcdef", 6);
        checkUnique(w, "abba", 2);
        checkUnique(w, "", 0);
    }

    private static void checkFixed(SlidingWindow w, int[] nums, int k, int expected) {
        int result = w.maxSumOfSize(nums, k);
        String status = result == expected ? "OK  " : "FAIL";
        System.out.printf("%s maxSumOfSize(%s, %d) = %d (expected %d)%n", status, Arrays.toString(nums), k, result, expected);
    }

    private static void checkUnique(SlidingWindow w, String s, int expected) {
        int result = w.longestUniqueSubstring(s);
        String status = result == expected ? "OK  " : "FAIL";
        System.out.printf("%s longestUniqueSubstring(\"%s\") = %d (expected %d)%n", status, s, result, expected);
    }
}

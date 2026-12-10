package exercises;

import java.util.Arrays;

public class LC2523_ClosestPrimeNumbersInRange {
    public int[] closestPrimes(int left, int right) {
        // your code here
        return null;
    }

    public static void main(String[] args) {
        LC2523_ClosestPrimeNumbersInRange s = new LC2523_ClosestPrimeNumbersInRange();
        check(s, 10, 19, new int[]{11, 13});
        check(s, 4, 6, new int[]{-1, -1});
        check(s, 1, 1, new int[]{-1, -1});
        check(s, 1, 10, new int[]{2, 3});
        check(s, 19, 31, new int[]{29, 31});
        check(s, 84, 98, new int[]{89, 97});
        check(s, 1, 1_000_000, new int[]{2, 3});
    }

    private static void check(LC2523_ClosestPrimeNumbersInRange s, int left, int right, int[] expected) {
        int[] result = s.closestPrimes(left, right);
        String status = Arrays.equals(result, expected) ? "OK  " : "FAIL";
        System.out.printf("%s closestPrimes(%d, %d) = %s (expected %s)%n", status, left, right, Arrays.toString(result), Arrays.toString(expected));
    }
}

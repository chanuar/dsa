package exercises;

public class LC1979_GcdOfArray {
    public int findGCD(int[] nums) {
        int min = nums[0];
        int max = nums[0];
        for (int i = 1; i < nums.length; i++) {
            min = Math.min(nums[i], min);
            max = Math.max(nums[i], max);
        }
        return gcd(max, min);
    }

    public int gcd(int a, int b) {
        while (b > 0) {
            int c = a % b;
            if (c == 0) {
                return b;
            } else {
                a = b;
                b = c;
            }
        }
        return a;
    }
}

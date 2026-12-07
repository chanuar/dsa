package exercises;

public class LC1979_GcdOfArray {
    public int findGCD(int[] nums) {
        int min = nums[0];
        int max = nums[0];
        for(int i=1; i < nums.length; i++){
            if(nums[i] < min){min = nums[i];};
            if(nums[i] > max){max = nums[i];};
        }
        return gcd(min, max);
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

public class BinaryExponentiation {
    // Returns base^exp using O(log exp) multiplications. exp >= 0.
    public long power(long base, int exp) {
        // your code here
        return 0;
    }

    public static void main(String[] args) {
        BinaryExponentiation b = new BinaryExponentiation();
        check(b, 2, 10, 1024);
        check(b, 3, 0, 1);
        check(b, 5, 1, 5);
        check(b, -2, 3, -8);
        check(b, 7, 13, 96889010407L);
        check(b, 2, 62, 4611686018427387904L);
    }

    private static void check(BinaryExponentiation b, long base, int exp, long expected) {
        long result = b.power(base, exp);
        String status = result == expected ? "OK  " : "FAIL";
        System.out.printf("%s power(%d, %d) = %d (expected %d)%n", status, base, exp, result, expected);
    }
}

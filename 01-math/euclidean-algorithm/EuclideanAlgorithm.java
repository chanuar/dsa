public class EuclideanAlgorithm {
    public int gcd(int a, int b) {
        a = Math.abs(a);
        b = Math.abs(b);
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

    public static void main(String[] args) {
        EuclideanAlgorithm e = new EuclideanAlgorithm();
        check(e, 48, 18, 6);
        check(e, 18, 48, 6);
        check(e, 17, 5, 1);
        check(e, 7, 7, 7);
        check(e, 12, 0, 12);
        check(e, 0, 12, 12);
        check(e, 1071, 462, 21);
        check(e, -12, 8, 4);
        check(e, 12, -8, 4);
        check(e, -12, -8, 4);
        check(e, 0, -5, 5);
    }

    private static void check(EuclideanAlgorithm e, int a, int b, int expected) {
        int result = e.gcd(a, b);
        String status = result == expected ? "OK  " : "FAIL";
        System.out.printf("%s gcd(%d, %d) = %d (expected %d)%n", status, a, b, result, expected);
    }
}

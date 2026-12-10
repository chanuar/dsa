package exercises;

public class LC204_CountPrimes {
    public int countPrimes(int n) {
        // your code here
        return 0;
    }

    public static void main(String[] args) {
        LC204_CountPrimes s = new LC204_CountPrimes();
        check(s, 10, 4);
        check(s, 0, 0);
        check(s, 1, 0);
        check(s, 2, 0);
        check(s, 3, 1);
        check(s, 100, 25);
        check(s, 5_000_000, 348_513);
    }

    private static void check(LC204_CountPrimes s, int n, int expected) {
        int result = s.countPrimes(n);
        String status = result == expected ? "OK  " : "FAIL";
        System.out.printf("%s countPrimes(%d) = %d (expected %d)%n", status, n, result, expected);
    }
}

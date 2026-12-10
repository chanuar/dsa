package exercises;

public class LC1175_PrimeArrangements {
    public int numPrimeArrangements(int n) {
        // your code here
        return 0;
    }

    public static void main(String[] args) {
        LC1175_PrimeArrangements s = new LC1175_PrimeArrangements();
        check(s, 5, 12);
        check(s, 100, 682289015);
        check(s, 1, 1);
        check(s, 2, 1);
        check(s, 3, 2);
        check(s, 4, 4);
        check(s, 10, 17280);
    }

    private static void check(LC1175_PrimeArrangements s, int n, int expected) {
        int result = s.numPrimeArrangements(n);
        String status = result == expected ? "OK  " : "FAIL";
        System.out.printf("%s numPrimeArrangements(%d) = %d (expected %d)%n", status, n, result, expected);
    }
}

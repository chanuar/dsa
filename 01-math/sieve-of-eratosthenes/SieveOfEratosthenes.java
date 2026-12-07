import java.util.ArrayList;
import java.util.List;

public class SieveOfEratosthenes {
    // Returns all primes <= n in ascending order.
    public List<Integer> primesUpTo(int n) {
        // your code here
        return new ArrayList<>();
    }

    public static void main(String[] args) {
        SieveOfEratosthenes s = new SieveOfEratosthenes();
        check(s, 10, List.of(2, 3, 5, 7));
        check(s, 2, List.of(2));
        check(s, 1, List.of());
        check(s, 0, List.of());
        check(s, 13, List.of(2, 3, 5, 7, 11, 13));
        check(s, 30, List.of(2, 3, 5, 7, 11, 13, 17, 19, 23, 29));
    }

    private static void check(SieveOfEratosthenes s, int n, List<Integer> expected) {
        List<Integer> result = s.primesUpTo(n);
        String status = expected.equals(result) ? "OK  " : "FAIL";
        System.out.printf("%s primesUpTo(%d) = %s (expected %s)%n", status, n, result, expected);
    }
}

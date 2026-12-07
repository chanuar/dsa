public class EuclideanAlgorithm {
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

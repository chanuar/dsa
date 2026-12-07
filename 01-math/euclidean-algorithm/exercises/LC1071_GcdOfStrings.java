package exercises;

public class LC1071_GcdOfStrings {
    public String gcdOfStrings(String str1, String str2) {
        if (!(str1 + str2).equals(str2 + str1)) {
            return "";
        }
        int num = gcd(str1.length(), str2.length());
        return str1.substring(0, num);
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

import java.util.Arrays;

public class Dijkstra {
    // n nodes numbered 0 .. n - 1. Each edge is {from, to, weight}: directed, weight >= 0.
    // Returns dist where dist[v] = cheapest total weight from start to v, or -1 if unreachable.
    public int[] shortestDistances(int n, int[][] edges, int start) {
        // your code here
        return null;
    }

    public static void main(String[] args) {
        Dijkstra d = new Dijkstra();
        // the direct edge 0 -> 1 (4) loses to 0 -> 2 -> 1 (1 + 2)
        int[][] g = {{0, 1, 4}, {0, 2, 1}, {2, 1, 2}, {1, 3, 1}, {2, 3, 5}};
        check(d, 4, g, 0, new int[]{0, 3, 1, 4});
        check(d, 4, g, 2, new int[]{-1, 2, 0, 3});

        int[][] big = {{0, 1, 10}, {0, 2, 3}, {2, 1, 4}, {1, 3, 2}, {2, 3, 8}, {3, 4, 7}, {2, 4, 2}};
        check(d, 5, big, 0, new int[]{0, 7, 3, 9, 5});

        check(d, 3, new int[][]{{0, 1, 1}}, 0, new int[]{0, 1, -1});
        check(d, 2, new int[][]{{0, 1, 0}}, 0, new int[]{0, 0});
        check(d, 1, new int[][]{}, 0, new int[]{0});
    }

    private static void check(Dijkstra d, int n, int[][] edges, int start, int[] expected) {
        int[] result = d.shortestDistances(n, edges, start);
        String status = Arrays.equals(result, expected) ? "OK  " : "FAIL";
        System.out.printf("%s shortestDistances(n=%d, start=%d) = %s (expected %s)%n", status, n, start, Arrays.toString(result), Arrays.toString(expected));
    }
}

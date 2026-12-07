import java.util.Arrays;

public class BFS {
    // graph[u] lists the neighbors of node u. Nodes are 0 .. graph.length - 1.
    // Returns dist where dist[v] = fewest edges from start to v, or -1 if v is unreachable.
    public int[] distances(int[][] graph, int start) {
        // your code here
        return null;
    }

    public static void main(String[] args) {
        BFS b = new BFS();
        //  0 - 1 - 3 - 4
        //   \     /
        //    2 --
        int[][] g = {{1, 2}, {0, 3}, {0, 3}, {1, 2, 4}, {3}};
        check(b, g, 0, new int[]{0, 1, 1, 2, 3});
        check(b, g, 4, new int[]{3, 2, 2, 1, 0});

        // two separate pieces: 0 - 1 and 2 - 3
        int[][] split = {{1}, {0}, {3}, {2}};
        check(b, split, 0, new int[]{0, 1, -1, -1});

        // directed: 0 -> 1 -> 2, nothing points back
        int[][] directed = {{1}, {2}, {}};
        check(b, directed, 1, new int[]{-1, 0, 1});

        check(b, new int[][]{{}}, 0, new int[]{0});
    }

    private static void check(BFS b, int[][] graph, int start, int[] expected) {
        int[] result = b.distances(graph, start);
        String status = Arrays.equals(result, expected) ? "OK  " : "FAIL";
        System.out.printf("%s distances(%s, %d) = %s (expected %s)%n", status, Arrays.deepToString(graph), start, Arrays.toString(result), Arrays.toString(expected));
    }
}

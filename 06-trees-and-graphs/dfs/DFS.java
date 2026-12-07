import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class DFS {
    // graph[u] lists the neighbors of node u. Nodes are 0 .. graph.length - 1.
    // Returns the nodes reachable from start in the order DFS first visits them,
    // trying each node's neighbors in the order they are listed.
    public List<Integer> visitOrder(int[][] graph, int start) {
        // your code here
        return new ArrayList<>();
    }

    public static void main(String[] args) {
        DFS d = new DFS();
        //  0 - 1 - 3 - 4
        //   \     /
        //    2 --
        int[][] g = {{1, 2}, {0, 3}, {0, 3}, {1, 2, 4}, {3}};
        check(d, g, 0, List.of(0, 1, 3, 2, 4));
        check(d, g, 4, List.of(4, 3, 1, 0, 2));

        //        0
        //      /   \
        //     1     2
        //    / \     \
        //   3   4     5
        int[][] tree = {{1, 2}, {3, 4}, {5}, {}, {}, {}};
        check(d, tree, 0, List.of(0, 1, 3, 4, 2, 5));

        // two separate pieces: 0 - 1 and 2 - 3
        int[][] split = {{1}, {0}, {3}, {2}};
        check(d, split, 2, List.of(2, 3));

        check(d, new int[][]{{}}, 0, List.of(0));
    }

    private static void check(DFS d, int[][] graph, int start, List<Integer> expected) {
        List<Integer> result = d.visitOrder(graph, start);
        String status = expected.equals(result) ? "OK  " : "FAIL";
        System.out.printf("%s visitOrder(%s, %d) = %s (expected %s)%n", status, Arrays.deepToString(graph), start, result, expected);
    }
}

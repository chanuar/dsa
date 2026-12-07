import java.util.Arrays;

public class FloydCycleDetection {
    static class ListNode {
        int val;
        ListNode next;

        ListNode(int val) {
            this.val = val;
        }
    }

    // Returns true if following next from head ever loops back.
    public boolean hasCycle(ListNode head) {
        // your code here
        return false;
    }

    // Returns the node where the cycle begins, or null if there is no cycle.
    public ListNode cycleStart(ListNode head) {
        // your code here
        return null;
    }

    public static void main(String[] args) {
        FloydCycleDetection f = new FloydCycleDetection();
        // pos = index the last node points back to, -1 = no cycle
        check(f, new int[]{3, 2, 0, -4}, 1);
        check(f, new int[]{1, 2}, 0);
        check(f, new int[]{1}, 0);
        check(f, new int[]{1, 2, 3, 4, 5}, 4);
        check(f, new int[]{1, 2, 3, 4, 5}, -1);
        check(f, new int[]{1}, -1);
        check(f, new int[]{}, -1);
    }

    // Builds the list and returns its nodes in order.
    private static ListNode[] build(int[] values, int pos) {
        ListNode[] nodes = new ListNode[values.length];
        for (int i = 0; i < values.length; i++) {
            nodes[i] = new ListNode(values[i]);
            if (i > 0) nodes[i - 1].next = nodes[i];
        }
        if (pos != -1) nodes[nodes.length - 1].next = nodes[pos];
        return nodes;
    }

    private static int indexOf(ListNode[] nodes, ListNode node) {
        for (int i = 0; i < nodes.length; i++) {
            if (nodes[i] == node) return i;
        }
        return -1;
    }

    private static void check(FloydCycleDetection f, int[] values, int pos) {
        String input = Arrays.toString(values) + ", pos " + pos;

        ListNode[] nodes = build(values, pos);
        ListNode head = nodes.length > 0 ? nodes[0] : null;
        boolean hasCycle = f.hasCycle(head);
        String status = hasCycle == (pos != -1) ? "OK  " : "FAIL";
        System.out.printf("%s hasCycle(%s) = %b (expected %b)%n", status, input, hasCycle, pos != -1);

        nodes = build(values, pos);
        head = nodes.length > 0 ? nodes[0] : null;
        int start = indexOf(nodes, f.cycleStart(head));
        status = start == pos ? "OK  " : "FAIL";
        System.out.printf("%s cycleStart(%s) = node %d (expected node %d)%n", status, input, start, pos);
    }
}

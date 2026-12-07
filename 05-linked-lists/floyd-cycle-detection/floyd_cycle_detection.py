class ListNode:
    def __init__(self, val):
        self.val = val
        self.next = None


# Returns True if following next from head ever loops back.
def has_cycle(head):
    # your code here
    pass


# Returns the node where the cycle begins, or None if there is no cycle.
def cycle_start(head):
    # your code here
    pass


# Builds the list and returns its nodes in order.
def build(values, pos):
    nodes = [ListNode(v) for v in values]
    for i in range(1, len(nodes)):
        nodes[i - 1].next = nodes[i]
    if pos != -1:
        nodes[-1].next = nodes[pos]
    return nodes


def index_of(nodes, node):
    for i, n in enumerate(nodes):
        if n is node:
            return i
    return -1


def check(values, pos):
    label = f"{values}, pos {pos}"

    nodes = build(values, pos)
    result = has_cycle(nodes[0] if nodes else None)
    status = "OK  " if result == (pos != -1) else "FAIL"
    print(f"{status} has_cycle({label}) = {result} (expected {pos != -1})")

    nodes = build(values, pos)
    start = index_of(nodes, cycle_start(nodes[0] if nodes else None))
    status = "OK  " if start == pos else "FAIL"
    print(f"{status} cycle_start({label}) = node {start} (expected node {pos})")


# pos = index the last node points back to, -1 = no cycle
check([3, 2, 0, -4], 1)
check([1, 2], 0)
check([1], 0)
check([1, 2, 3, 4, 5], 4)
check([1, 2, 3, 4, 5], -1)
check([1], -1)
check([], -1)

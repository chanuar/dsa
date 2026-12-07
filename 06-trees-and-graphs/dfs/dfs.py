# graph[u] lists the neighbors of node u. Nodes are 0 .. len(graph) - 1.
# Returns the nodes reachable from start in the order DFS first visits them,
# trying each node's neighbors in the order they are listed.
def visit_order(graph, start):
    # your code here
    pass


def check(graph, start, expected):
    result = visit_order(graph, start)
    status = "OK  " if result == expected else "FAIL"
    print(f"{status} visit_order({graph}, {start}) = {result} (expected {expected})")


#  0 - 1 - 3 - 4
#   \     /
#    2 --
g = [[1, 2], [0, 3], [0, 3], [1, 2, 4], [3]]
check(g, 0, [0, 1, 3, 2, 4])
check(g, 4, [4, 3, 1, 0, 2])

#        0
#      /   \
#     1     2
#    / \     \
#   3   4     5
tree = [[1, 2], [3, 4], [5], [], [], []]
check(tree, 0, [0, 1, 3, 4, 2, 5])

# two separate pieces: 0 - 1 and 2 - 3
split = [[1], [0], [3], [2]]
check(split, 2, [2, 3])

check([[]], 0, [0])

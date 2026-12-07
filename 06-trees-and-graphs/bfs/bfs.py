# graph[u] lists the neighbors of node u. Nodes are 0 .. len(graph) - 1.
# Returns dist where dist[v] = fewest edges from start to v, or -1 if v is unreachable.
def distances(graph, start):
    # your code here
    pass


def check(graph, start, expected):
    result = distances(graph, start)
    status = "OK  " if result == expected else "FAIL"
    print(f"{status} distances({graph}, {start}) = {result} (expected {expected})")


#  0 - 1 - 3 - 4
#   \     /
#    2 --
g = [[1, 2], [0, 3], [0, 3], [1, 2, 4], [3]]
check(g, 0, [0, 1, 1, 2, 3])
check(g, 4, [3, 2, 2, 1, 0])

# two separate pieces: 0 - 1 and 2 - 3
split = [[1], [0], [3], [2]]
check(split, 0, [0, 1, -1, -1])

# directed: 0 -> 1 -> 2, nothing points back
directed = [[1], [2], []]
check(directed, 1, [-1, 0, 1])

check([[]], 0, [0])

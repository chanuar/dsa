# n nodes numbered 0 .. n - 1. Each edge is (from, to, weight): directed, weight >= 0.
# Returns dist where dist[v] = cheapest total weight from start to v, or -1 if unreachable.
def shortest_distances(n, edges, start):
    # your code here
    pass


def check(n, edges, start, expected):
    result = shortest_distances(n, edges, start)
    status = "OK  " if result == expected else "FAIL"
    print(f"{status} shortest_distances(n={n}, start={start}) = {result} (expected {expected})")


# the direct edge 0 -> 1 (4) loses to 0 -> 2 -> 1 (1 + 2)
g = [(0, 1, 4), (0, 2, 1), (2, 1, 2), (1, 3, 1), (2, 3, 5)]
check(4, g, 0, [0, 3, 1, 4])
check(4, g, 2, [-1, 2, 0, 3])

big = [(0, 1, 10), (0, 2, 3), (2, 1, 4), (1, 3, 2), (2, 3, 8), (3, 4, 7), (2, 4, 2)]
check(5, big, 0, [0, 7, 3, 9, 5])

check(3, [(0, 1, 1)], 0, [0, 1, -1])
check(2, [(0, 1, 0)], 0, [0, 0])
check(1, [], 0, [0])

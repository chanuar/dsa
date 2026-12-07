# Returns the k-th smallest element (k = 1 is the minimum).
# You may reorder nums.
def kth_smallest(nums, k):
    # your code here
    pass


def check(nums, k, expected):
    result = kth_smallest(list(nums), k)
    status = "OK  " if result == expected else "FAIL"
    print(f"{status} kth_smallest({nums}, {k}) = {result} (expected {expected})")


check([3, 2, 1, 5, 6, 4], 2, 2)
check([3, 2, 1, 5, 6, 4], 1, 1)
check([3, 2, 1, 5, 6, 4], 6, 6)
check([3, 2, 3, 1, 2, 4, 5, 5, 6], 4, 3)
check([7], 1, 7)
check([-5, 10, -1, 0, 8], 3, 0)

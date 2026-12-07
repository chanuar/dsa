# Sorts nums in ascending order, in place.
# You can add helper functions.
def merge_sort(nums):
    # your code here
    pass


def check(nums, expected):
    result = list(nums)
    merge_sort(result)
    status = "OK  " if result == expected else "FAIL"
    print(f"{status} merge_sort({nums}) = {result} (expected {expected})")


check([5, 2, 4, 6, 1, 3], [1, 2, 3, 4, 5, 6])
check([3, 3, 1, 2, 1], [1, 1, 2, 3, 3])
check([-1, 5, -3, 0], [-3, -1, 0, 5])
check([5, 4, 3, 2, 1], [1, 2, 3, 4, 5])
check([1, 2, 3], [1, 2, 3])
check([1], [1])
check([], [])

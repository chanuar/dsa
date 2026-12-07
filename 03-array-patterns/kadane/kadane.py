# nums is non-empty. Returns the largest sum of a contiguous subarray.
def max_subarray_sum(nums):
    # your code here
    pass


def check(nums, expected):
    result = max_subarray_sum(nums)
    status = "OK  " if result == expected else "FAIL"
    print(f"{status} max_subarray_sum({nums}) = {result} (expected {expected})")


check([-2, 1, -3, 4, -1, 2, 1, -5, 4], 6)
check([1], 1)
check([5, 4, -1, 7, 8], 23)
check([-3, -1, -2], -1)
check([2, -1, 2, -1, 2], 4)
check([-1, 3, -4, 5, -2], 5)

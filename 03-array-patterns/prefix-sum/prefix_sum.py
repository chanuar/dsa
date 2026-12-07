# Returns a list of length n + 1 where prefix[i] = nums[0] + ... + nums[i - 1].
# prefix[0] = 0.
def build_prefix(nums):
    # your code here
    pass


# Returns nums[left] + ... + nums[right] (both inclusive) in O(1) using prefix.
def range_sum(prefix, left, right):
    # your code here
    pass


def check_build(nums, expected):
    result = build_prefix(nums)
    status = "OK  " if result == expected else "FAIL"
    print(f"{status} build_prefix({nums}) = {result} (expected {expected})")


def check_range(prefix, left, right, expected):
    result = range_sum(prefix, left, right)
    status = "OK  " if result == expected else "FAIL"
    print(f"{status} range_sum({left}, {right}) = {result} (expected {expected})")


check_build([3, 1, 4, 1, 5, 9], [0, 3, 4, 8, 9, 14, 23])
check_build([5], [0, 5])
check_build([], [0])
check_build([-1, 2, -3], [0, -1, 1, -2])

# prefix of [3, 1, 4, 1, 5, 9]
prefix = [0, 3, 4, 8, 9, 14, 23]
check_range(prefix, 0, 2, 8)
check_range(prefix, 1, 3, 6)
check_range(prefix, 2, 2, 4)
check_range(prefix, 3, 5, 15)
check_range(prefix, 0, 5, 23)

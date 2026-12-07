# Opposite ends. nums is sorted ascending and has at most one valid pair.
# Returns [i, j] with i < j and nums[i] + nums[j] == target, or None if none.
def pair_with_sum(nums, target):
    # your code here
    pass


# Same direction. nums is sorted ascending.
# Removes duplicates in place, keeping the order, and returns how many
# unique values are now at the start of nums.
def remove_duplicates(nums):
    # your code here
    pass


def check_pair(nums, target, expected):
    result = pair_with_sum(nums, target)
    status = "OK  " if result == expected else "FAIL"
    print(f"{status} pair_with_sum({nums}, {target}) = {result} (expected {expected})")


def check_dedup(nums, expected):
    copy = list(nums)
    k = remove_duplicates(copy)
    result = copy[:k] if isinstance(k, int) else None
    status = "OK  " if k == len(expected) and result == expected else "FAIL"
    print(f"{status} remove_duplicates({nums}) = {k} -> {result} (expected {len(expected)} -> {expected})")


check_pair([1, 2, 3, 4, 6], 6, [1, 3])
check_pair([2, 5, 9, 11], 11, [0, 2])
check_pair([1, 3], 4, [0, 1])
check_pair([-3, -1, 0, 2, 5], 4, [1, 4])
check_pair([1, 2, 3], 7, None)

check_dedup([1, 1, 2], [1, 2])
check_dedup([0, 0, 1, 1, 1, 2, 2, 3, 3, 4], [0, 1, 2, 3, 4])
check_dedup([1, 2, 3], [1, 2, 3])
check_dedup([7], [7])
check_dedup([], [])

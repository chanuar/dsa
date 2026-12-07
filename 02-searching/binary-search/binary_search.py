# nums is sorted ascending with no duplicates.
# Returns the index of target, or -1 if it is not there.
def search(nums, target):
    # your code here
    pass


def check(nums, target, expected):
    result = search(nums, target)
    status = "OK  " if result == expected else "FAIL"
    print(f"{status} search({nums}, {target}) = {result} (expected {expected})")


check([1, 3, 5, 7, 9], 7, 3)
check([1, 3, 5, 7, 9], 1, 0)
check([1, 3, 5, 7, 9], 9, 4)
check([1, 3, 5, 7, 9], 4, -1)
check([1, 3, 5, 7, 9], 10, -1)
check([5], 5, 0)
check([], 5, -1)
check([-8, -2, 0, 4, 11, 20], -2, 1)

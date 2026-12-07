# Fixed-size window. 1 <= k <= len(nums).
# Returns the largest sum of any k consecutive elements.
def max_sum_of_size(nums, k):
    # your code here
    pass


# Variable-size window.
# Returns the length of the longest substring with no repeated characters.
def longest_unique_substring(s):
    # your code here
    pass


def check_fixed(nums, k, expected):
    result = max_sum_of_size(nums, k)
    status = "OK  " if result == expected else "FAIL"
    print(f"{status} max_sum_of_size({nums}, {k}) = {result} (expected {expected})")


def check_unique(s, expected):
    result = longest_unique_substring(s)
    status = "OK  " if result == expected else "FAIL"
    print(f'{status} longest_unique_substring("{s}") = {result} (expected {expected})')


check_fixed([2, 1, 5, 1, 3, 2], 3, 9)
check_fixed([2, 3, 4, 1, 5], 2, 7)
check_fixed([1, 2, 3, 4, 5], 5, 15)
check_fixed([4], 1, 4)
check_fixed([-1, -2, -3], 2, -3)

check_unique("abcabcbb", 3)
check_unique("bbbbb", 1)
check_unique("pwwkew", 3)
check_unique("abcdef", 6)
check_unique("abba", 2)
check_unique("", 0)

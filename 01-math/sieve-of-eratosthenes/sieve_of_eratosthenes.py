# Returns all primes <= n in ascending order.
def primes_up_to(n):
    # your code here
    pass


def check(n, expected):
    result = primes_up_to(n)
    status = "OK  " if result == expected else "FAIL"
    print(f"{status} primes_up_to({n}) = {result} (expected {expected})")


check(10, [2, 3, 5, 7])
check(2, [2])
check(1, [])
check(0, [])
check(13, [2, 3, 5, 7, 11, 13])
check(30, [2, 3, 5, 7, 11, 13, 17, 19, 23, 29])

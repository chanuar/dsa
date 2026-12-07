# Returns base ** exp using O(log exp) multiplications. exp >= 0.
def power(base, exp):
    # your code here
    pass


def check(base, exp, expected):
    result = power(base, exp)
    status = "OK  " if result == expected else "FAIL"
    print(f"{status} power({base}, {exp}) = {result} (expected {expected})")


check(2, 10, 1024)
check(3, 0, 1)
check(5, 1, 5)
check(-2, 3, -8)
check(7, 13, 96889010407)
check(2, 100, 1267650600228229401496703205376)

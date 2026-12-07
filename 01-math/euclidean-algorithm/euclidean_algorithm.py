def gcd(a, b):
    a = abs(a)
    b = abs(b)
    while b > 0:
        c = a % b
        if c == 0:
            return b
        else:
            a = b
            b = c
    return a

print(gcd(48, 18))


def check(a, b, expected):
    result = gcd(a, b)
    status = "OK  " if result == expected else "FAIL"
    print(f"{status} gcd({a}, {b}) = {result} (expected {expected})")


check(48, 18, 6)
check(18, 48, 6)
check(17, 5, 1)
check(7, 7, 7)
check(12, 0, 12)
check(0, 12, 12)
check(1071, 462, 21)
check(-12, 8, 4)
check(12, -8, 4)
check(-12, -8, 4)
check(0, -5, 5)

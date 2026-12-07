def gcd(a, b):
    while b > 0:
        c = a % b
        if c == 0:
            return b
        else:
            a = b
            b = c
    return a

print(gcd(48, 18))
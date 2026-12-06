# ![Euclidean Algorithm — Greatest Common Divisor](assets/header.svg)

## Overview

What is the largest square that can tile a **48 × 18** rectangle exactly? Its side must divide both dimensions. Euclid's algorithm finds the greatest common divisor (GCD) using only remainders.

## Time & Space Complexity

| Worst-case time | Auxiliary space |
| --- | --- |
| `O(log(min(a, b) + 1))` for positive inputs | `O(1)` for the iterative loop |

This counts each remainder operation on fixed-width integers as one step. Consecutive Fibonacci numbers give the slowest reduction.

## Core Concept

Write `a = q × b + r`. Every divisor of both `a` and `b` also divides `r = a − q × b`. Conversely, every divisor of `b` and `r` divides `a`. So **the pair changes, but its GCD stays the same**.

```python
def gcd(a, b):
    a, b = abs(a), abs(b)
    while b:
        a, b = b, a % b
    return a
```

Each remainder is smaller than the divisor. When the second value reaches zero, the first is the answer. This also handles `gcd(a, 0) = |a|` and returns `0` for `gcd(0, 0)` by convention.

## Algorithm Visualization

<picture>
  <source media="(prefers-reduced-motion: reduce)" srcset="assets/gcd-tiling.svg">
  <source media="(prefers-color-scheme: dark)" srcset="assets/euclid-number-line-dark.gif">
  <img src="assets/euclid-number-line-light.gif" alt="Dividing 48 by 18 leaves 12. Dividing 18 by 12 leaves 6. Dividing 12 by 6 leaves zero, so the GCD is 6.">
</picture>

Start at 0 and jump by 18. Two jumps reach 36, leaving 12 to reach 48. On the next line, 18 becomes the target and 12 becomes the jump size. The first jump size that lands exactly on its target is the GCD.

[See the same divisions as a static rectangle tiling](assets/gcd-tiling.svg).

## Step-by-step Example

| Current pair | Division | Next pair |
| --- | --- | --- |
| `(48, 18)` | 48 = 2 × 18 + **12** | `(18, 12)` |
| `(18, 12)` | 18 = 1 × 12 + **6** | `(12, 6)` |
| `(12, 6)` | 12 = 2 × 6 + **0** | `(6, 0)` |

**Return 6.** A square of side 6 fits eight times across and three times down.

## When to Use It

- **Simplify a fraction.** Divide both terms of `48/18` by 6 to get `8/3`.
- **Find a shared unit.** The longest equal pieces you can cut from lengths 48 and 18, with nothing left over, have length 6.
- **Test for coprimality.** Two integers are coprime exactly when their GCD is 1.

Implementation stubs · [Java](EuclideanAlgorithm.java) · [Python](euclidean_algorithm.py)

[Exercises](exercises/) · [Back to the algorithm index](../../README.md#algorithm-index)

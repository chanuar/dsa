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
  <source media="(prefers-color-scheme: dark)" srcset="assets/euclid-trace-dark.gif">
  <img src="assets/euclid-trace.gif" alt="Euclid's loop on a 48 by 18 rectangle. Each division fits squares into the remaining strip. The remainders are 12, then 6, then 0, so the GCD is 6.">
</picture>

The number inside a square is its side length. The unfilled strip becomes the next input. [View the static diagram](assets/gcd-tiling.svg).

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

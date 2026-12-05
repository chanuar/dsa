# Euclidean Algorithm

## Summary

The greatest common divisor (GCD) of two positive integers is the largest integer that divides both exactly. Euclid’s observation is that replacing the larger number with the remainder leaves the common divisors unchanged. For example, any number that divides both 48 and 18 also divides the leftover 12, because 12 = 48 − 2 × 18. The reasoning works in reverse too.

## Visual walkthrough

What is the largest square tile that fits a **48 × 18** rectangle a whole number of times in both directions?

![A 48 by 18 rectangle splits into two squares of side 18, one of side 12, and two of side 6. The successive remainders are 12, 6, and 0.](gcd-tiling.svg)

Read the drawing from left to right. Each time, fit the largest square possible into the remaining rectangle. The last two squares fit exactly, so the final side length, **6**, is the GCD. A 6 × 6 tile covers the original rectangle in 8 columns and 3 rows.

## Complexity

For positive inputs `a` and `b`, the iterative algorithm takes O(log(min(a, b))) remainder operations and O(1) auxiliary space.

[Java](EuclideanAlgorithm.java) · [Python](euclidean_algorithm.py) · [Exercises](exercises/) · [Back to the index](../../README.md#algorithm-index)

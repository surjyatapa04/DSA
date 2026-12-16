# Count Primes

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an integer `n`, return *the number of prime numbers that are strictly less than* `n`.

 

Original
Java
 **Example 1:** 

```
Input: n = 10
Output: 4
Explanation: There are 4 prime numbers less than 10, they are 2, 3, 5, 7.

```

 **Example 2:** 

```
Input: n = 0
Output: 0

```

 **Example 3:** 

```
Input: n = 1
Output: 0

```

 

 **Constraints:** 

- `0 <= n <= 5 * 106`

## Solution

**Language:** Java  
**Runtime:** 2042 ms (beats 5.01%)  
**Memory:** 41.9 MB (beats 96.25%)  
**Submitted:** 2026-12-16T17:23:48.328Z  

```java
class Solution {
    public int countPrimes(int n) {
        if (n <= 2) {
            return 0;
        }
        int count = 1;
        n = n - 1;
        if (n % 2 == 0) {
            n--;
        }
        while (n > 2) {
            boolean isPrime = true;
            for (int i = 3; i * i <= n; i += 2) {
                if (n % i == 0) {
                    isPrime = false;
                    break;
                }
            }
            if (isPrime) {
                count++;
            }
            n -= 2;
        }
        return count;
    }
}

```

---

[View on LeetCode](https://leetcode.com/problems/count-primes/)
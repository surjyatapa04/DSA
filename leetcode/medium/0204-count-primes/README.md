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
**Runtime:** 126 ms (beats 32.48%)  
**Memory:** 51 MB (beats 13.60%)  
**Submitted:** 2026-12-16T16:26:51.398Z  

```java
class Solution {
    public int countPrimes(int n) {
        boolean[] crossedOut = new boolean[n];
        int count = 0;

        for (int i = 2; i < n; i++) {
            if (!crossedOut[i]) {
                count++;
                for (int j = i * 2; j < n; j += i) {
                    crossedOut[j] = true;
                }
            }
        }

        return count;
    }
}

```

---

[View on LeetCode](https://leetcode.com/problems/count-primes/)
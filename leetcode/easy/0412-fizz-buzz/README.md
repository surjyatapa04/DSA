# Fizz Buzz

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an integer `n`, return *a string array* `answer` *(**1-indexed**) where* :

- `answer[i] == "FizzBuzz"` if `i` is divisible by `3` and `5`.
- `answer[i] == "Fizz"` if `i` is divisible by `3`.
- `answer[i] == "Buzz"` if `i` is divisible by `5`.
- `answer[i] == i` (as a string) if none of the above conditions are true.

 

Original
Java
 **Example 1:** 

```
Input: n = 3
Output: ["1","2","Fizz"]

```

 **Example 2:** 

```
Input: n = 5
Output: ["1","2","Fizz","4","Buzz"]

```

 **Example 3:** 

```
Input: n = 15
Output: ["1","2","Fizz","4","Buzz","Fizz","7","8","Fizz","Buzz","11","Fizz","13","14","FizzBuzz"]

```

 

 **Constraints:** 

- `1 <= n <= 104`

## Solution

**Language:** Java  
**Runtime:** 3 ms (beats 4.14%)  
**Memory:** 47.3 MB (beats 5.44%)  
**Submitted:** 2026-12-16T15:50:58.208Z  

```java
class Solution {
    public List<String> fizzBuzz(int n) {
       List<String> ans = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            StringBuilder sb = new StringBuilder();
            if (i % 3 == 0) sb.append("Fizz");
            if (i % 5 == 0) sb.append("Buzz");
            if (sb.length() == 0) sb.append(i);
            ans.add(sb.toString());
        }
        return ans;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/fizz-buzz/)
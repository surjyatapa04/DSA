# Move Zeroes

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an integer array `nums`, move all `0`'s to the end of it while maintaining the relative order of the non-zero elements.

 **Note** that you must do this in-place without making a copy of the array.

 

Original
Java
 **Example 1:** 

```
Input: nums = [0,1,0,3,12]
Output: [1,3,12,0,0]

```

 **Example 2:** 

```
Input: nums = [0]
Output: [0]

```

 

 **Constraints:** 

- `1 <= nums.length <= 104`
- `-231 <= nums[i] <= 231 - 1`

 

 **Follow up:** Could you minimize the total number of operations done?

## Solution

**Language:** Java  
**Runtime:** 2 ms (beats 97.75%)  
**Memory:** 47.5 MB (beats 19.18%)  
**Submitted:** 2026-12-18T14:28:56.594Z  

```java
class Solution {
    public void moveZeroes(int[] nums) {
        int k=0;
        for( int num:nums){
            if(num!=0){
                nums[k++]=num;
            }
        }
        while (k < nums.length) {
            nums[k++] = 0;
        }
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/move-zeroes/)
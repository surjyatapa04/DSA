class Solution {
    public int searchInsert(int[] nums, int target) {
      int l=0;
      int r=nums.length-1;
      while(l<=r){
        int m= l+(r-l)/2;
        if (nums[m] == target) {
                return m; // Target found
            } else if (nums[m] < target) {
                l = m + 1; // Search right half
            } else {
                r = m - 1; // Search left half
            }
      }  
      return l;
    }
}
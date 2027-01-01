class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int count = 0;
        int max_count = 0;
        int length = nums.length;
        for (int i = 0 ; i < length ; i++)
     {
        if (nums[i] == 1)
        count++;    
      else
      count = 0;
      if (count > max_count) // tries to update max_count every iteration if condition is met
      max_count = count;
     }
     return max_count;
    }
}
class Solution {
    public void moveZeroes (int nums[])
 {
        int insertpos = 0;
        int length = nums.length;

        for (int i = 0 ; i < length ; i++)
        {
            if (nums[i] != 0)
            {
                nums[insertpos] = nums [i];
                insertpos++;
            }
        }
        for (int i = insertpos; i < length; i++)
        {
            nums[i]=0;
        }
    }
}
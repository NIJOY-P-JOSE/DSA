class Solution {
    public int[] pivotArray(int[] nums, int pivot) {
        int start = 0;
        int end = nums.length-1;

        int[] ans = new int[end+1];

        for(int i = 0, j = end; i < nums.length; i++, j--)
        {
            // Place smaller elements from the left
            if(nums[i] < pivot)
            {
                ans[start] = nums[i];
                start++;
            }

            // Place greater elements from the right
            if(nums[j] > pivot)
            {
                ans[end] = nums[j];
                end--;
            }
        }

        // Fill the remaining positions with pivot
        while(start <= end)
        {
            ans[start] = pivot;
            start++;
        }

        return ans;
    }
}

class Solution {
    public void sortColors(int[] nums) {
        int start = 0;
        int end = nums.length-1;
        int k = 0, temp = 0;

        while(k<=end){
            if(nums[k]==0){
                temp = nums[k];
                nums[k] = nums[start];
                nums[start] = temp;
                start++;
                k++;
            }
            else if(nums[k]==2){
                temp = nums[k];
                nums[k] = nums[end];
                nums[end] = temp;
                end--;
            }
            else
                k++;
        }
    }
}

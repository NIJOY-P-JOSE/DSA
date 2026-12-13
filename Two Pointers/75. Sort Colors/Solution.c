void sortColors(int* nums, int numsSize) {
    int i=0,temp,j=numsSize-1,k=0;
    while(k<=j)
    {
        if(nums[k]==0)
        {
            temp=nums[i];
            nums[i]=nums[k];
            nums[k]=temp;
            i++;
            k++;
        }
        else if(nums[k]==2)
        {
            temp=nums[j];
            nums[j]=nums[k];
            nums[k]=temp;
            j--;
        }
        else
        {
            k++;
        }
    }
}

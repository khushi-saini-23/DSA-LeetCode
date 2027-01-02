class Solution {
    public void nextPermutation(int[] nums) {
        int n=nums.length;
        int golaindex=-1;
        for(int i=n-1;i>0;i--){
            if(nums[i-1]<nums[i]){
                golaindex=i-1;
                break;
            }
        }
        if(golaindex!=-1){
            int swapindex=-1;
            for(int i=n-1;i>golaindex;i--){
                if(nums[i]>nums[golaindex]){
                    swapindex=i;
                    break;
                }
            }
            swap(nums,golaindex,swapindex);
        }
        reverse(nums,golaindex+1,n-1);
    }
    public void swap(int []nums,int i,int j){
        int temp=nums[i];
        nums[i]=nums[j];
        nums[j]=temp;
    }
    public void reverse(int[] nums,int left,int right){
        while(right>left){
            swap(nums,left++,right--);
        }
    }
}
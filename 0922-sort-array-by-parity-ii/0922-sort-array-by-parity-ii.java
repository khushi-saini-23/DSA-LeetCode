class Solution {
    public int[] sortArrayByParityII(int[] nums) {
       int n=nums.length;
       int even=0;
       int odd=1;
       while(odd<n && even<n){
        if(nums[even]%2!=0 && nums[odd]%2==0){
            int temp=nums[even];
            nums[even]=nums[odd];
            nums[odd]=temp;
        }else if(nums[even]%2!=0){
            odd+=2;
        }else{
            even+=2;
        }
       }
       return nums;
    }
}
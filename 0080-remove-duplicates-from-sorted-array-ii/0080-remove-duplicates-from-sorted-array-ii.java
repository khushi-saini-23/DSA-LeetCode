class Solution {
    public int removeDuplicates(int[] nums) {
        int low=2;
        int high=2;
        while(high<nums.length){
            if(nums[high]!=nums[low-2]){
                nums[low]=nums[high];
                low++;
            }
            high++;
        }
        return low;
    }
}
class Solution {
    public long subArrayRanges(int[] nums) {
        long ans=0;
        for(int l=0;l<nums.length;l++){
            int low=nums[l], high=nums[l];
            for(int r=l+1;r<nums.length;r++){
                low=Math.min(low,nums[r]);
                high=Math.max(high,nums[r]);
                ans+=(long)high-low;
            }
        }
        return ans;
    }
}
class Solution {
    public int maximumGap(int[] nums) {
        Arrays.sort(nums);
        if(nums.length < 2) return 0;
        int maxdiff = 0;
        for(int i=1; i<nums.length; i++){
            maxdiff = Math.max(maxdiff,nums[i]-nums[i-1]);
        }
        return maxdiff;
    }
}
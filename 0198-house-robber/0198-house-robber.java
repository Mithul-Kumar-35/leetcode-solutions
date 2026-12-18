class Solution {
    public int rob(int[] nums) {
        
        int prevh1 = 0;
        int prevh2 = 0;
        for(int num : nums){
            int max = Math.max(prevh1 , prevh2 + num);
            prevh2 = prevh1;
            prevh1 = max;
        }
        return prevh1;

    }
}

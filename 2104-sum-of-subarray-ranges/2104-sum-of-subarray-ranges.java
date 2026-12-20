class Solution {
    public long subArrayRanges(int[] nums) {
        long res = 0;
        for(int i=0; i<nums.length; i++){
            int small = Integer.MAX_VALUE;
            int big = Integer.MIN_VALUE;
            for(int j=i; j<nums.length; j++){
                small = Math.min(small,nums[j]);
                big = Math.max(big,nums[j]);
                res += Math.abs(big-small);
            }
            
        }
        return res;
    }
}
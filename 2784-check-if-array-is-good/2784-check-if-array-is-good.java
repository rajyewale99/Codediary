class Solution {
    public boolean isGood(int[] nums) {
        int n = nums.length-1;
        Arrays.sort(nums);
        boolean flag = true;
        for(int i=0; i<nums.length-1; i++){
            if(nums[i]!=i+1){
                flag = false;
                return flag;
            }
        }
        if(nums[nums.length-1]!=n) flag = false;
        return flag;
    }
}
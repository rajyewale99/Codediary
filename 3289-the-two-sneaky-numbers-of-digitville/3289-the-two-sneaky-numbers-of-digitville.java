class Solution {
    public int[] getSneakyNumbers(int[] nums) {
        HashMap<Integer,Integer>map = new HashMap<>();
        for(int i=0; i<nums.length; i++){
            map.put(nums[i], map.getOrDefault(nums[i],0)+1);
        }
        int ans[] = new int[2];
        int k = 0;
        for(int i : map.keySet()){
            if(map.get(i)==2){
                ans[k++]=i;
            }
        }
        return ans;
    }
}
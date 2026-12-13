class Solution {
    public int firstUniqueFreq(int[] nums) {
        HashMap<Integer,Integer>map = new HashMap<>();
        for(int i=0; i<nums.length; i++){
            map.put(nums[i], map.getOrDefault(nums[i],0)+1);
        }
        
        HashMap<Integer,Integer>freqmap = new HashMap<>();
        HashSet<Integer> set = new HashSet<>();
        for(int i=0; i<nums.length; i++){
            int freq = map.get(nums[i]);
            if(!set.contains(nums[i])){
                freqmap.put(freq, freqmap.getOrDefault(freq, 0) + 1);
                set.add(nums[i]);
            }
        }

        for(int i=0; i<nums.length; i++){
            int freq = map.get(nums[i]);
            if(freqmap.get(freq) == 1){
                return nums[i];
            }
        }
        return -1;
    }
}
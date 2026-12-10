class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        // ArrayList<Integer>ls = new ArrayList<>();
        // for(int i=0; i<nums.length; i++){
        //     ls.add(nums[i]);
        // }
        // for(int i=0; i<operations.length; i++){
        //     int idx = ls.indexOf(operations[i][0]);
        //     ls.set(idx, operations[i][1]);
        // }
        // for(int i=0; i<nums.length; i++){
        //     nums[i] = ls.get(i);
        // }
        // return nums;

        HashMap<Integer, Integer>map = new HashMap<>();
        for(int i=0; i<nums.length; i++){
            map.put(nums[i], i);
        }
        for(int i=0; i<operations.length; i++){
            int oldval = operations[i][0];
            int newval = operations[i][1];

            int idx = map.get(oldval);
            nums[idx] = newval;

            map.remove(oldval);
            map.put(newval, idx);
        }
        return nums;
    }
}
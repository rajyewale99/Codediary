class Solution {
    public boolean isPrime(int n){
        boolean flag = false;
        if(n<=1) return false;
        if(n==2) return true;
        for(int i=2; i<n; i++){
            if(n%i==0){
                return false;
            }
        }
        return true;
    }
    public boolean checkPrimeFrequency(int[] nums) {
        HashMap<Integer, Integer>map = new HashMap<>();
        for(int i=0; i<nums.length; i++){
            map.put(nums[i], map.getOrDefault(nums[i],0)+1);
        }
        for(Map.Entry<Integer,Integer>m : map.entrySet()){
            if(isPrime(m.getValue())){
                return true;
            }
        }
        return false;
    }
}
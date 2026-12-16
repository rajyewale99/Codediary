class Solution {
    public boolean isGCD(int a, int b){
        int small = Math.min(a,b);
        for(int i=small; i>1; i--){
            if(a%i==0 && b%i==0) return false;
        }
        return true;
    }
    public int countBeautifulPairs(int[] nums) {
        int ans = 0;
        for(int i=0; i<nums.length; i++){
            String str1 = String.valueOf(nums[i]);
            int a = str1.charAt(0)-'0';
            System.out.print(a);
            for(int j=i+1; j<nums.length; j++){
                String str2 = String.valueOf(nums[j]);
                int b = str2.charAt(str2.length()-1)-'0';
                if(isGCD(a,b)){
                    ans++;
                }
            }
        }
        return ans;
    }
}
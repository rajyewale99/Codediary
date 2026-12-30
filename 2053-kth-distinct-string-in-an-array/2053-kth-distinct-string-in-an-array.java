class Solution {
    public String kthDistinct(String[] arr, int k) {
        int res = 0;
        HashMap <String, Integer> map = new HashMap<>();
        for(int i=0; i<arr.length; i++){
            map.put(arr[i], map.getOrDefault(arr[i],0)+1);
        }
        for(int i=0; i<arr.length; i++){
            if((map.get(arr[i]))==1){
                res++;
            }
            if(res==k){
                return arr[i];
            }
        }
        return "";
    }
}
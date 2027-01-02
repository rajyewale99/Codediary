class Solution {
    public int secondHighest(String s) {
        HashSet<Integer>set = new HashSet<>();
        for(int i=0; i<s.length(); i++){
            if(s.charAt(i)>=48 && s.charAt(i)<=57){
                set.add(s.charAt(i)-'0');
            }
        }
        int arr[] = new int[set.size()];
        int j = 0;
        for(int i: set){
            arr[j++] = i;
        }
        Arrays.sort(arr);
        if(arr.length>1){
            return arr[arr.length-2];
        }
        return -1;
    }
}
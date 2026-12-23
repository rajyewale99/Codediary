class Solution {
    public String check(String str){
        HashMap<Character,Integer>map=new HashMap<>();
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<str.length();i++){
            if(!map.containsKey(str.charAt(i))){
                map.put(str.charAt(i),i);
            }
            sb.append(map.get(str.charAt(i))+" ");
        }
        return sb.toString();
    }
    public boolean isIsomorphic(String s, String t) {
        String str1=check(s);
        String str2=check(t);
        return str1.equals(str2);
    }
}
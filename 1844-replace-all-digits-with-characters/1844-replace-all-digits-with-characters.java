class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder();
        for(int i=0; i<s.length(); i++){
            if(s.charAt(i)>='a' && s.charAt(i)<='z'){
                sb.append(s.charAt(i));
            }else{
                char c = sb.charAt(i - 1);
                sb.append((char)(c+s.charAt(i)-'0'));
            }
        }
        return sb.toString();
    }
}
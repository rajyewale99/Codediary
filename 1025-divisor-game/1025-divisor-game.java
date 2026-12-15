class Solution {
    public boolean divisorGame(int n) {
        for(int i=1; i<n; i++){
            if(n%2==0){
                return true;
            }
        }
        return false;
    }
}
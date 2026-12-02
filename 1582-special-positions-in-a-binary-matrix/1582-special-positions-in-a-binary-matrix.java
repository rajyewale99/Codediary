class Solution {
    public int numSpecial(int[][] mat) {
        int ans = 0;

        for(int i=0;i<mat.length; i++){
            for(int j=0; j<mat[0].length; j++){
                if(mat[i][j]==1){
                    boolean flag = true;
                    for(int m=0; m<mat[0].length; m++){
                        if(m==j) continue;
                        if(mat[i][m]!=0) flag = false;
                    }
                    for(int n=0; n<mat.length; n++){
                        if(n==i) continue;
                        if(mat[n][j]!=0) flag = false;
                    }
                    if(flag) ans++;
                }
            }
        }
        return ans;
    }
}
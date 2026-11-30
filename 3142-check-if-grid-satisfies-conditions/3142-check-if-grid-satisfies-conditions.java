class Solution {
    public boolean satisfiesConditions(int[][] grid) {
        boolean flag = true;
        if(grid[0].length==1){
            for(int i=0; i<grid.length-1; i++){
                if(grid[i][0] != grid[i+1][0]){
                    flag = false;
                }
            }
        }
        for(int i=0; i<grid.length; i++){
            for(int j=0; j<grid[0].length-1; j++){
                if(grid[i][j]==grid[i][j+1]){
                    flag = false;
                }
            }
        }
        for(int i=0; i<grid.length-1; i++){
            for(int j=0; j<grid[0].length; j++){
                if(grid[i][j] != grid[i+1][j]){
                    flag = false;
                }
            }
        }
        return flag;
    }
}
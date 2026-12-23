class Solution {
    public int[][] generateMatrix(int n) {
        int row = 0;
        int col = 0;
        int rown = n-1;
        int colm = n-1;
        int [][] ans = new int[n][n];
        int j = 1;
        while(row<=rown && col<=colm){
            for(int i=col;i<=colm;i++){
                ans[row][i] = j;
                j++;
            }
            row++;
            for(int i=row;i<=rown;i++){
                ans[i][colm] = j;
                j++;
            }
            colm--;
            if(row<=rown){
                for(int i=colm;i>=col;i--){
                ans[rown][i] = j;
                j++;
                }
                rown--;
            }
            if(col<=colm){
                for(int i=rown;i>=row;i--){
                ans[i][col] = j;
                j++;
                }
                col++;
            }
        }
        return ans;
    }
}
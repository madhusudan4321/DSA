class Solution {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>>ans = new ArrayList<>();
        int [][] dp  = new int[numRows][numRows];
        for(int i=0;i<numRows;i++){
            dp[0][i] = 1;
        }
        for(int i=0;i<numRows;i++){
            dp[i][0] = 1;
        }
        for(int i=1;i<numRows;i++){
            for(int j=1;j<numRows;j++){
                dp[i][j] = dp[i-1][j]+dp[i][j-1];
            }
        }
        int k = 0;
        for(int i=0;i<numRows;i++){
            List<Integer>l1 = new ArrayList<>();
            int row = i;
            int col = 0;
            while(row>=0 && col<=i){
                l1.add(dp[row][col]);
                row--;
                col++;
            }
            ans.add(l1);
        }
        return ans;
    }
}
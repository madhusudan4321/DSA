class Solution {
    public List<Integer> getRow(int rowIndex) {
        int[][]dp = new int[rowIndex+1][rowIndex+1];
        for(int i=0;i<=rowIndex;i++){
            dp[0][i] = 1;
        }
        for(int i=0;i<=rowIndex;i++){
            dp[i][0] = 1;
        }
        List<Integer>ans = new ArrayList<>();
        for(int i=1;i<=rowIndex;i++){
            for(int j=1;j<=rowIndex;j++){
                dp[i][j] = dp[i-1][j]+dp[i][j-1];
            }
        }
        int i = rowIndex;
        int j = 0;
        while(i>=0 && j<=rowIndex){
            ans.add(dp[i][j]);
            i--;
            j++;
        }
        return ans;
    }
}
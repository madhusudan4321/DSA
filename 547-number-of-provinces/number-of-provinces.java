class Solution {
    public void dfs(int u,int[][]isConnected,boolean[]vis){
        vis[u]=true;
        for(int i=0;i<isConnected.length;i++){
            if(isConnected[u][i]==1 && !vis[i]){
                dfs(i,isConnected,vis);
            }
        }
    }
    public int findCircleNum(int[][] isConnected) {
        int count = 0;
        int n = isConnected.length;
        boolean[]vis = new boolean[n];
        for(int i=0;i<n;i++){
            if(!vis[i]){
                dfs(i,isConnected,vis);
                count++;
            }
        }
        return count;
    }
}
class Solution {
    void dfs(int u,int[][]isConnected,boolean[]vis){
        vis[u] = true;
        for(int v=0;v<isConnected.length;v++){
            if(isConnected[u][v]==1 && !vis[v]){
                dfs(v,isConnected,vis);
            }
        }
    }
    public int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;
        boolean[]vis = new boolean[n];
        
        int count = 0;
        for(int i=0;i<n;i++){
            if(!vis[i]){
                dfs(i,isConnected,vis);
                count++;
            }
        }
        return count;
    }
}
class Solution {
    public void dfs(int u,int v,char[][]grid,boolean[][]vis,int n,int m){
        if(u<0 || v<0 || u>=n || v>=m) return;

        if(grid[u][v]=='1' && !vis[u][v]){
            vis[u][v]=true;
            dfs(u+1,v,grid,vis,n,m);
            dfs(u-1,v,grid,vis,n,m);
            dfs(u,v+1,grid,vis,n,m);
            dfs(u,v-1,grid,vis,n,m);
        }
    }
    public int numIslands(char[][] grid) {
        int count = 0;
        int n = grid.length;
        int m = grid[0].length;
        boolean[][]vis = new boolean[n][m];
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(grid[i][j]=='1' && !vis[i][j]){
                    dfs(i,j,grid,vis,n,m);
                    count++;
                }
            }
        }
        return count;
    }
}
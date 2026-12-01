class Solution {
    void dfs(int u,ArrayList<ArrayList<Integer>>adj,boolean[]vis){
        vis[u] = true;
        for(int v:adj.get(u)){
            if(!vis[v]){
                dfs(v,adj,vis);
            }
        }
    }
    public int findCircleNum(int[][] isConnected) {
        ArrayList<ArrayList<Integer>>adj = new ArrayList<>();
        int n = isConnected.length;
        boolean[]vis = new boolean[n+1];
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }
        int m = isConnected[0].length;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(isConnected[i][j]==1 && i!=j){
                    adj.get(i).add(j);
                    adj.get(j).add(i);
                }
            }
        }
        int count = 0;
        for(int i=0;i<n;i++){
            if(!vis[i]){
                dfs(i,adj,vis);
                count++;
            }
        }
        return count;
    }
}
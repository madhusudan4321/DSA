class Solution {
    public int bfs(ArrayList<ArrayList<Integer>>adj,boolean[]vis,int src,int n){
        Queue<Integer>q = new ArrayDeque<>();
        vis[src]=true;
        q.add(src);
        while(!q.isEmpty()){
            int u = q.peek();
            if(adj.get(u).size()==n){
                return u;
            }
            q.poll();
            for(int v:adj.get(u)){
                if(!vis[v]){
                    vis[v]=true;
                    q.add(v);
                }
            }
        }
        return 0;
    }
    public int findCenter(int[][] edges) {
        int n = edges.length+1;
        ArrayList<ArrayList<Integer>>adj = new ArrayList<>();
        for(int i=0;i<n+1;i++){
            adj.add(new ArrayList<>());
        }
        for(int []ed:edges){
            int u = ed[0];
            int v = ed[1];
            adj.get(u).add(v);
            adj.get(v).add(u);
        }
        boolean []vis = new boolean[n+1];
        Arrays.fill(vis,false);
        return bfs(adj,vis,1,n-1);
    }   
}
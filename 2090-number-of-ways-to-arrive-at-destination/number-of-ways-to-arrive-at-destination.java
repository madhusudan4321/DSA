class Pair{
    int node;
    long weight;
    Pair(int node,long weight){
        this.node = node;
        this.weight = weight;
    }
}
class Solution {
    public int dijkstra(int src,int dest,ArrayList<ArrayList<Pair>>adj,int n){
        PriorityQueue<Pair>pq = new PriorityQueue<>((a,b)->Long.compare(a.weight,b.weight));
        int MOD = 1000000007;
        long []dist = new long[n];
        Arrays.fill(dist,Long.MAX_VALUE);
        int ways[] = new int[n];
        Arrays.fill(ways,0);
        dist[src] = 0;
        ways[src] = 1; 
        pq.add(new Pair(src,0));
        while(!pq.isEmpty()){
            Pair curr = pq.poll();
            int u = curr.node;
            long d = curr.weight;
            if(d>dist[u]) continue;
            for(Pair e:adj.get(u)){
                int v = e.node;
                long wt = e.weight;
                if(dist[v]>dist[u]+wt){
                    dist[v] = dist[u]+wt;
                    ways[v] = ways[u];
                    pq.add(new Pair(v,dist[v]));
                }else if(dist[v]==dist[u]+wt){
                    ways[v] = (ways[u]+ways[v])%MOD;
                }
            }
        }
        return ways[dest];
    }
    public int countPaths(int n, int[][] roads) {
        int V = n;
        ArrayList<ArrayList<Pair>>adj = new ArrayList<>();
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }
        for(int i=0;i<roads.length;i++){
            int u = roads[i][0];
            int v = roads[i][1];
            int wt = roads[i][2];

            adj.get(u).add(new Pair(v,wt));
            adj.get(v).add(new Pair(u,wt));
        }
        int src = 0;
        int dest = n-1;

        return dijkstra(src,dest,adj,n);
    }
}
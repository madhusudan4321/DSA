class Pair{
    int node;
    int weight;
    Pair(int node,int weight){
        this.node = node;
        this.weight = weight;
    }
};
class Solution {
    public int dijkstra(ArrayList<ArrayList<Pair>>adjlist,int[]dist,int n,int src){
        PriorityQueue<Pair>pq = new PriorityQueue<>((a,b)->Integer.compare(a.weight,b.weight));
        dist[src] = 0;
        pq.add(new Pair(src,0));
        int ans = -1;
        while(!pq.isEmpty()){
            int u = pq.peek().node;
            pq.remove();
            for(Pair e:adjlist.get(u)){
                int v = e.node;
                int wt = e.weight;
                if(dist[v]>dist[u]+wt){
                    dist[v] = dist[u]+wt;
                    pq.add(new Pair(v,dist[v]));
                }
            }
        }
        for(int i= 1;i<dist.length;i++){
            if(dist[i]==Integer.MAX_VALUE){
                return -1;
            }else{
                ans= Math.max(ans,dist[i]);
            }
        }
        return ans;
    }
    public int networkDelayTime(int[][] times, int n, int k) {
        ArrayList<ArrayList<Pair>>adjlist = new ArrayList<>();
        for(int i=0;i<=n;i++){
            adjlist.add(new ArrayList<>());
        }
        for(int i=0;i<times.length;i++){
            int u = times[i][0];
            int v = times[i][1];
            int wt = times[i][2];

            adjlist.get(u).add(new Pair(v,wt));
        }
        int[] dist = new int[n+1];
        Arrays.fill(dist,Integer.MAX_VALUE);
        return dijkstra(adjlist,dist,n,k);
        
    }
}
class Pair{
    int node;
    int weight;
    Pair(int node,int weight){
        this.node = node;
        this.weight = weight;
    }
}
class Solution {
    public int dijkstra(int src,int dest,ArrayList<ArrayList<Pair>>adjlist,int n){
        PriorityQueue<Pair>pq = new PriorityQueue<>((a,b)->Integer.compare(a.weight,b.weight));
        int dist[] = new int[n];
        Arrays.fill(dist,Integer.MAX_VALUE);
        dist[src] = 0;
        pq.add(new Pair(src,0));
        int maxi = Integer.MIN_VALUE;
        while(!pq.isEmpty()){
            Pair curr = pq.poll();
            int u = curr.node;
            if(curr.weight>dist[u]) continue;
            
            for(Pair e:adjlist.get(u)){
                int v = e.node;
                int wt = e.weight;
                int newEffort = Math.max(dist[u], wt);
                if(newEffort < dist[v]){
                dist[v] = newEffort;
                pq.add(new Pair(v, newEffort));
                }
            }
        }
        return dist[dest];
    }
    public int minimumEffortPath(int[][] heights) {
        int rows = heights.length;
        int cols = heights[0].length;
        int V = rows*cols;

        ArrayList<ArrayList<Pair>>adjlist = new ArrayList<>();
        for(int i=0;i<V;i++){
            adjlist.add(new ArrayList<>());
        }
        int []dr = {-1,1,0,0};
        int []dc = {0,0,-1,1};

        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                int u = i*cols+j;
                for(int k=0;k<4;k++){
                    int nr = i+dr[k];
                    int nc = j+dc[k];

                    if(nr>=0 && nr<rows && nc>=0 && nc<cols){
                        int v = nr*cols+nc;
                        int wt = Math.abs(heights[i][j]-heights[nr][nc]);

                        adjlist.get(u).add(new Pair(v,wt));
                    }
                }
            }
        }
        int src = 0;
        int dest = (rows - 1) * cols + (cols - 1);
        return dijkstra(src,dest,adjlist,V);
    }
}
class Solution {
    int ans = 0;
    public void bfs(ArrayList<ArrayList<Integer>>adj,int[]indegree,int []score,int n){
        int total = 1<<n;
        int []pre = new int[n];

        for(int u=0;u<n;u++){
            for(int v:adj.get(u)){
                pre[v] |= (1<<u);
            }
        }
        int []dp = new int[total];

        Arrays.fill(dp,Integer.MIN_VALUE);
        dp[0]=0;
        for(int mask =0; mask<total;mask++){
            if(dp[mask]==Integer.MIN_VALUE){
                continue;
            }
            int order = Integer.bitCount(mask)+1;
            for(int i=0;i<n;i++){
                if((mask&(1<<i))!=0){
                    continue;
                }
                if((pre[i] & mask)==pre[i]){
                    int newMask = mask | (1<<i);
                    dp[newMask] = Math.max(dp[newMask],dp[mask]+order*score[i]);
                }   
            }
        }
        ans = dp[total-1];
    }
    public int maxProfit(int n, int[][] edges, int[] score) {
        ArrayList<ArrayList<Integer>>adj = new ArrayList<>();
        int indegree[] = new int[n];
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }
        for(int []num:edges){
            int u = num[0];
            int v = num[1];
            
            adj.get(u).add(v);
            indegree[v]++;
        }
        bfs(adj,indegree,score,n);
        return  ans;
    }
}
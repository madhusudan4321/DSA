class Solution {
    public int findCenter(int[][] edges) {
        int arr[] = new int[1000000];
        for(int []ed:edges){
            arr[ed[0]]++;
            arr[ed[1]]++;
        }
        if(arr[edges[0][0]]>arr[edges[0][1]]){
            return edges[0][0];
        }
        return edges[0][1];
    }
}
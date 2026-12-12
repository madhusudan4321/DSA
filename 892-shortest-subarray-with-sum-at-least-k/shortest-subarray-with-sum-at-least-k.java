class Solution {
    public int shortestSubarray(int[] nums, int k) {
        int n = nums.length;
        int []prefix = new int[n+1];
        for(int i=0;i<n;i++){
            prefix[i+1]=prefix[i]+nums[i];
        }

        Deque<Integer>dq = new ArrayDeque<>();
        int mini = Integer.MAX_VALUE;
        for(int i=0;i<=n;i++){
            while(!dq.isEmpty() && prefix[i]-prefix[dq.peekFirst()]>=k){
                mini = Math.min(mini,i-dq.peekFirst());
                dq.pollFirst();
            }
            while(!dq.isEmpty() && prefix[dq.peekLast()]>=prefix[i]){
                dq.pollLast();
            }

            dq.offerLast(i);
        }
        if(mini==Integer.MAX_VALUE){
            return -1;
        }
        return mini;
    }
}
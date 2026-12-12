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
            while(!dq.isEmpty() && prefix[dq.peekLast()]>=prefix[i]){// we are doing this because smaller prefix sum which produces larger number and smaller subarray size is better than prefix sum which produces the smaller number(after subtraction) and larger subarray size because it has more chances of satisfying the kth conditon!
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
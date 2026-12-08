class Solution {
    public int minimumAverageDifference(int[] nums) {
        long sum = 0;
        for(int i=0;i<nums.length;i++){
            sum+=nums[i];
        }

        long mini = Integer.MAX_VALUE;
        int ans = 0;
        long rightsum=0,leftsum=0;
        for(int i=0;i<nums.length;i++){
            leftsum+=nums[i];
            rightsum = sum-leftsum;
            
            int rightlen = nums.length-(i+1);
            if(rightlen>0){
                rightsum/=rightlen;
            }
            
            long avgdiff = Math.abs((leftsum/(i+1))-rightsum);
            
            if(avgdiff<mini){
                mini = Math.min(mini,avgdiff);
                ans = i;
            }

        }
        return ans;
    }
}
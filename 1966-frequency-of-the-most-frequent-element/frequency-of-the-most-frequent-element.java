class Solution {
    public int maxFrequency(int[] nums, int k) {
        Arrays.sort(nums);
        int maxi = Integer.MIN_VALUE;
        long windowsum = 0;
        long windowsize = 0;
        int j = 0;
        for(int i=0;i<nums.length;i++){
            windowsum+=nums[i];
            windowsize = i-j+1;
            long ops = nums[i]*windowsize-windowsum;
            if(ops>k){
                windowsum-=nums[j];
                j++;
            }
            maxi = Math.max(maxi,i-j+1);
        }
        return maxi;
    }
}
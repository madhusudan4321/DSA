class Solution {
    public long maxProduct(int[] nums) {
        long maxi = Long.MIN_VALUE;
        long maxi2 = Long.MIN_VALUE;
        int idx = -1;
        for(int i=0;i<nums.length;i++){
            if(Math.abs(nums[i])>maxi){
                maxi = Math.abs(nums[i]);
                idx = i;
            }
        }
        for(int j=0;j<nums.length;j++){
            if(j!=idx){
                maxi2 = Math.max(maxi2,Math.abs(nums[j]));
            }
        }
        return maxi*maxi2*100000;
    }
}
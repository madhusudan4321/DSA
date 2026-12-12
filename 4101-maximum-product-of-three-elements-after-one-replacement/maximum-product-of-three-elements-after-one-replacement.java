class Solution {
    public long maxProduct(int[] nums) {
        long maxi = Long.MIN_VALUE;
        long maxi2 = Long.MIN_VALUE;
        for(int i=0;i<nums.length;i++){
            int val = Math.abs(nums[i]);
            if(maxi<val){
                maxi2 = maxi;
                maxi = val;
            }else if(maxi2<val){
                maxi2 = val;
            }
        }
        return maxi*maxi2*100000;
    }
}
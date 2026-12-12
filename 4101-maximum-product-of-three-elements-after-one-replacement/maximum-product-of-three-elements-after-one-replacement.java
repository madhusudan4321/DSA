class Solution {
    public long maxProduct(int[] nums) {
        long maxi = 0;
        long maxi2 = 0;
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
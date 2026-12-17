class Solution {
    public boolean check(int[] nums) {
        int n = nums.length;
        int rem = 1;
        for(int i=0;i<n;i++){
            if(nums[i]>nums[(i+1)%n] && rem==0){
                return false;
            }else if(nums[i]>nums[(i+1)%n]){
                rem--;
            }
        }
        return true;
    }
}
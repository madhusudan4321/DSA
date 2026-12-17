class Solution {
    public boolean check(int[] nums) {
        int idx = 0;
        int mini = Integer.MAX_VALUE;
        for(int i=0;i<nums.length;i++){
            if(nums[i]<mini){
                mini = nums[i];
                idx = i;
            }
        }
        int n = nums.length;
        int rem = 1;
        for(int i=0;i<n;i++){
            if(nums[(i+idx)%n]>nums[(i+1+idx)%n] && rem==0){
                return false;
            }else if(nums[(i+idx)%n]>nums[(i+1+idx)%n]){
                rem--;
            }
        }
        return true;
    }
}
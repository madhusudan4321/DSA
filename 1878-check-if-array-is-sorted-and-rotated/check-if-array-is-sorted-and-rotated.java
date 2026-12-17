class Solution {
    public boolean Sorted(int []nums,int rem,int i,int n){
        if(i<n && nums[i]>nums[(i+1)%n] && rem<=0){
            return false;
        }else if(i<n && nums[i]>nums[(i+1)%n]){
            rem--;
        }
        if(i>=n){
            return true;
        }
        return Sorted(nums,rem,i+1,n);
    }
    public boolean check(int[] nums) {
        return Sorted(nums,1,0,nums.length);
    }
}
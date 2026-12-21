class Solution {
    public int missingNumber(int[] nums) {
        int ans = 0;
        for(int i=0;i<nums.length;i++){
            ans+=nums[i];
        }
        int n = nums.length;
        return ((n*(n+1))/2)-ans;
    }
}
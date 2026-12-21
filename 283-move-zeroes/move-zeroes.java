class Solution {
    public void moveZeroes(int[] nums) {
        int right = 0;
        int left = 0;
        while(right<nums.length){
            while(left<nums.length && nums[left]==0){
                left++;
            }
            if(left == nums.length) break;
            int temp = nums[left];
            nums[left] = nums[right];
            nums[right] = temp;
            right++;
            left++;
        }
    }
}
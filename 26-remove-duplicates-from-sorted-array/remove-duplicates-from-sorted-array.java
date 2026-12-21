class Solution {
    public int removeDuplicates(int[] nums) {
        int left = 0;
        int right = 0;
        while(left<nums.length){
            while(right<nums.length && nums[right]<=nums[left]){
                right++;
            }
            if(right==nums.length)break;
            int temp = nums[left+1];
            nums[left+1] = nums[right];
            nums[right] = temp;
            left++;
        }
        return left+1;
    }
}
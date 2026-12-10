class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int[]mp = new int[1000005];
        for(int i=0;i<nums.length;i++){
            mp[nums[i]] = i;
        }
        for(int i=0;i<operations.length;i++){
            int idx = mp[operations[i][0]];
            nums[idx] = operations[i][1];
            mp[nums[idx]] = idx;
        }
        return nums;
    }
}
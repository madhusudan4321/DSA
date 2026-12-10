class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int[]mp = new int[1000001];
        for(int i=0;i<nums.length;i++){
            mp[nums[i]] = i+1;
        }
        for(int i=0;i<operations.length;i++){
            int idx = mp[operations[i][0]];
            nums[idx-1] = operations[i][1];
            mp[nums[idx-1]] = idx;
        }
        return nums;
    }
}
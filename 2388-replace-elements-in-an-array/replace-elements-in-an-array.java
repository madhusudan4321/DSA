class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer>mp = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            mp.put(nums[i],i);
        }
        for(int[]it:operations){
            int i = mp.get(it[0]);
            nums[i] = it[1];
            mp.put(nums[i],i);
        }
        return nums;
    }
}
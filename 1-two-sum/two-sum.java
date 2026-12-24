class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer,Integer>mp = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            if(mp.containsKey(target-nums[i])){
                int ans = mp.get(target-nums[i]);
                return new int[]{ans,i};
            }
            mp.put(nums[i],i);
        }
        return new int[]{};
    }
}
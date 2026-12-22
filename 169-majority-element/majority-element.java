class Solution {
    public int majorityElement(int[] nums) {
        HashMap<Integer,Integer>mp = new HashMap<>();
        int maxi = Integer.MIN_VALUE;
        int ans = 0;
        for(int i=0;i<nums.length;i++){
            mp.put(nums[i],mp.getOrDefault(nums[i],0)+1);
            if(mp.get(nums[i])>maxi){
                maxi = mp.get(nums[i]);
                ans = nums[i];
            }
        }
        return ans;
    }
}
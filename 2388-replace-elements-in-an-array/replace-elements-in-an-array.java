class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer>mp = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            mp.put(nums[i],i);
        }
        for(int []it:operations){
            if(mp.containsKey(it[0])){
                Integer value = mp.remove(it[0]);
                mp.put(it[1],value);
            }
        }
        for(Map.Entry<Integer,Integer>it:mp.entrySet()){
            nums[it.getValue()] = it.getKey();
        }
        return nums;
    }
}
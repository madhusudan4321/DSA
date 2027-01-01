class Solution {
    public List<Integer> majorityElement(int[] nums) {
        List<Integer>ans = new ArrayList<>();
        int n = nums.length;
        HashMap<Integer,Integer>mp = new HashMap<>();
        for(int i:nums){
            mp.put(i,mp.getOrDefault(i,0)+1);
            if(mp.get(i)>n/3 && !ans.contains(i)){
                ans.add(i);
            }
        }
        return ans;
    }
}
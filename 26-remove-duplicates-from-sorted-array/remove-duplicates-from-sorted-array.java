class Solution {
    public int removeDuplicates(int[] nums) {
        Set<Integer>ans = new HashSet<>();
        for(int i=0;i<nums.length;i++){
            ans.add(nums[i]);
        }
        int i = 0;
        for(int num:ans){
            nums[i] = num;
            i++;
        }
        Arrays.sort(nums,0,ans.size());
        return ans.size();
    }
}
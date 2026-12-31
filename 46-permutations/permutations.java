class Solution {
    void getpermute(int[]nums,int idx,int n,List<List<Integer>>ans){
        if(idx==n){
            ans.add(Arrays.stream(nums).boxed().collect(Collectors.toList()));
            return;
        }
        for(int i=idx;i<n;i++){
            int temp = nums[idx];
            nums[idx] = nums[i];
            nums[i] = temp;
            getpermute(nums,idx+1,n,ans);
            temp = nums[idx];
            nums[idx] = nums[i];
            nums[i] = temp;
        }
    }
    public List<List<Integer>> permute(int[] nums) {
        int n = nums.length;
        List<List<Integer>>ans = new ArrayList<>();
        getpermute(nums,0,n,ans);
        return ans;
    }
}
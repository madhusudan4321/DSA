class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>>ans = new ArrayList<>();
        Set<List<Integer>>st = new HashSet<>();
        int i = 0;
        int n = nums.length;
        Arrays.sort(nums);
        while(i<n){
            int j = i+1;
            int k = n-1;

            while(j<k){
                if(i!=j && i!=k && j!=k){
                    int sum = nums[i]+nums[j]+nums[k];
                    if(sum==0){
                        st.add(Arrays.asList(nums[i],nums[j],nums[k]));
                        j++;
                        k--;
                    }else if(sum<0){
                        j++;
                    }else{
                        k--;
                    }
                }
            }
            i++;
        }
        for(List<Integer>it:st){
            ans.add(it);
        }
        return ans;
    }
}
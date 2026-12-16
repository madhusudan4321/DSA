class Solution {
    public int longestSubarray(int[] nums) {
        int []prefix = new int[nums.length];
        int []suffix = new int[nums.length];
        prefix[0] = 1;
        int n = nums.length;
        suffix[n-1] = 1;
        int maxpre = prefix[0];
        int maxsuff = suffix[n-1];
        for(int i=1,j=n-2;i<n && j>=0;i++,j--){
            if(nums[i-1]<=nums[i]){
                prefix[i] = prefix[i-1]+1;
            }else{
                prefix[i] = 1;
            }
            maxpre = Math.max(maxpre,prefix[i]);
            if(nums[j]<=nums[j+1]){
                suffix[j] = suffix[j+1]+1;
            }else{
                suffix[j] = 1;
            }
            maxsuff = Math.max(maxsuff,suffix[j]);
        }

        int maxi = Math.max(maxpre,maxsuff);
        for(int i=0;i<n;i++){
            int left = (i>0)?prefix[i-1]:0;
            int right = (i<n-1)?suffix[i+1]:0;
            
            maxi = Math.max(maxi,left+1);
            maxi = Math.max(maxi,right+1);
            if(i>0 && i<n-1 && nums[i-1]<=nums[i+1]){
                maxi = Math.max(maxi,left+1+right);
            }
        }
        return maxi;
    }
}
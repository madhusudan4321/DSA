class Solution {
    public int[] rearrangeArray(int[] nums) {
        int n = nums.length;
        int []positive = new int[n/2];
        int []negative = new int[n/2];
        int p = 0;
        int ne = 0;
        int ans[] = new int[n];
        for(int num:nums){
            if(num<0){
                negative[ne] = num;
                ne++;
            }else{
                positive[p] = num;
                p++;
            }
        }
        int j = 0;
        for(int i=0;i<n/2;i++){
            ans[j]=positive[i];
            ans[j+1] = negative[i];
            j+=2;
        }
        return ans;
        
    }
}
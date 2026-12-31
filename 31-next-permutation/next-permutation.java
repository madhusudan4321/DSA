class Solution {
    public void nextPermutation(int[] nums) {
        int j = -1;
        for(int i=nums.length-2;i>=0;i--){
            if(nums[i]<nums[i+1]){
                j=i;
                break;
            }
        }
        if(j!=-1){
            for(int i=nums.length-1;i>=0;i--){
                if(nums[i]>nums[j]){
                    int temp = nums[i];
                    nums[i] = nums[j];
                    nums[j] = temp;
                    break;
                }
            }
        }
        j = j+1;
        int right = nums.length-1;
        while(j<right){
            int temp = nums[j];
            nums[j] = nums[right];
            nums[right] = temp;
            j++;
            right--;
        }
    }
}
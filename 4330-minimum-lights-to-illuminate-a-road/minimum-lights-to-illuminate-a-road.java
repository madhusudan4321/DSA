class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int diff[] = new int[n+1];
        for(int i=0;i<n;i++){
            if(lights[i]>0){
                int startidx = Math.max(0,i-lights[i]);
                int endidx = Math.min(n-1,i+lights[i]);
                diff[startidx]++;
                diff[endidx+1]--;
                
            }
        }
        int count = 0;
        int len = 0;
        int sum = 0;
        for(int i=0;i<n;i++){
            sum+=diff[i];
            if(sum==0){
                len++;
            }else{
                count+= (len+2)/3;
                len=0;
            }
        }

        count+=(len+2)/3;
        return count;

    }
}
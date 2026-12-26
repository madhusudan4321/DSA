class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> ans = new ArrayList<>();
        boolean []bulb = new boolean[101];
        Arrays.fill(bulb,false);
        for(int i:bulbs){
            bulb[i] = !bulb[i];
        }
        for(int i=0;i<101;i++){
            if(bulb[i]){
                ans.add(i);
            }
        }
        return ans;
    }
}
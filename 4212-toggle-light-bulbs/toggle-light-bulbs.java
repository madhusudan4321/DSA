class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> ans = new ArrayList<>();
        boolean []bulb = new boolean[101];
        Arrays.fill(bulb,false);
        for(int i:bulbs){
            bulb[i] = !bulb[i];
        }
        for(int i:bulbs){
            if(bulb[i]){
                ans.add(i);
                bulb[i] = false;
            }
        }
        Collections.sort(ans);
        return ans;
    }
}
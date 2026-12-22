class Solution {
    public int minDeletion(String s, int k) {
        int []count = new int[26];
        int dist = 0;
        Arrays.fill(count,Integer.MAX_VALUE);
        for(int i=0;i<s.length();i++){
            int ch = s.charAt(i)-'a';
            if(count[ch]==Integer.MAX_VALUE){
                dist++;
                count[ch] = 0;
            }
            count[ch]++;
        }
        Arrays.sort(count);
        int c = 0;
        if(dist>k){
            int j = 0;
            while(j<dist-k){
                c+=count[j];
                j++;
            }
        }
        return c;
    }
}
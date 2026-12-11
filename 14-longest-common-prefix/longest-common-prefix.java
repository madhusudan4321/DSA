class Solution {
    public String longestCommonPrefix(String[] strs) {
        int len = strs[0].length();
        String check = strs[0];
        String ans = "";
        for(int i=0;i<len;i++){
            boolean isequal = true;
            for(int j=0;j<strs.length;j++){
                if(strs[j].length()<=i){
                    isequal = false;
                    break;
                }
                if(strs[j].charAt(i)!=check.charAt(i)){
                    isequal = false;
                    break;
                }
            }
            if(isequal){
                ans+=check.charAt(i);
            }else{
                break;
            }
        }
        return ans;
    }
}
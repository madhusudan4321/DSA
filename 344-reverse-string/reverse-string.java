class Solution {
    public void reverseString(char[] s) {
        StringBuilder sb = new StringBuilder("");
        for(int i=0;i<s.length;i++){
            sb.append(s[i]);
        }
        sb.reverse();
        for(int i=0;i<s.length;i++){
            s[i] = sb.charAt(i);
        }
    }
}
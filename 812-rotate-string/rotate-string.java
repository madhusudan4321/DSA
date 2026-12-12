class Solution {
    public boolean rotateString(String s, String goal) {
        if(s.length()!=goal.length()) return false;
        int n = s.length();
        for(int i=0;i<s.length();i++){
            int j = 0;
            while(j<s.length() && s.charAt((i+j)%n) == goal.charAt(j)){
                j++;
            }
            if(n==j) return true;
        }
        return false;
    }
}
class Solution {
    public boolean rotateString(String s, String goal) {
        int i = 0;
        int n = s.length();
        while(i<n){
            s+=s.charAt(0);
            s = s.substring(1,n+1);
            i++;
            if(goal.equals(s)){
                return true;
            }
        }
        return false;
    }
}
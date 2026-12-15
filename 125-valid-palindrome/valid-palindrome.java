class Solution {
    public boolean Palindrom(StringBuilder sb,int left,int right){
        if(sb.charAt(left)!=sb.charAt(right)){
            return false;
        }
        if(left>=right) return true;
        return Palindrom(sb,left+1,right-1);
    }
    public boolean isPalindrome(String s) {
        StringBuilder sb = new StringBuilder();
        for(int i=0;i<s.length();i++){
            if(Character.isLetterOrDigit(s.charAt(i))){
                sb.append(Character.toLowerCase(s.charAt(i)));
            }
        }
        if(sb.isEmpty()) return true;
        int left = 0;
        int right = sb.length()-1;
        return Palindrom(sb,left,right);
    }
}
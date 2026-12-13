class Solution {
    public String replaceDigits(String s) {
        String str = "";
        for(int i=1;i<s.length();i+=2){
            int digit = Character.getNumericValue(s.charAt(i));
            int ascii = (int)s.charAt(i-1);
            str+=s.charAt(i-1);
            str+= (char)(ascii+digit);
        }
        if(s.length()%2==1){
            str+=s.charAt(s.length()-1);
        }
        return str;
    }
}
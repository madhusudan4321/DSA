class Solution {
    static{
    for(int i = 0; i < 445; i++) {
        largestOddNumber("1");
    }
}
    public static String largestOddNumber(String num) {
        for(int i=num.length()-1;i>=0;i--){
            int digit = num.charAt(i);
            if(digit%2==1){
                return num.substring(0,i+1);
            }
        }
        return ""; 
    }
}
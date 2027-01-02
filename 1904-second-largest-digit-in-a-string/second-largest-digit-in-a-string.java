class Solution {
    public int secondHighest(String s) {
        int maxi = -1;
        int secondlar = -1;
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            if(Character.isDigit(ch)){
                int digit = ch-'0';
                if(digit>maxi){
                    secondlar = maxi;
                    maxi = digit;
                }else{
                    if(digit!=maxi){
                        secondlar = Math.max(secondlar,digit);
                    }
                }
            }
        }
        return secondlar;
    }
}
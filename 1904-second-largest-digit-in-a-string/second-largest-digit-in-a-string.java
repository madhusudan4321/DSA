class Solution {
    public int secondHighest(String s) {
        int maxi = -1;
        int secondlar = -1;
        for(int i=0;i<s.length();i++){
            int digit = s.charAt(i)-'0';
            if(digit>=0 && digit<=9){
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
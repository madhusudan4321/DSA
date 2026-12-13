class Solution {
    public String replaceDigits(String s) {
        char [] arr = s.toCharArray();
        for(int i=1;i<arr.length;i+=2){
            char ch = (char)(s.charAt(i-1) + s.charAt(i)-'0');
            arr[i] = ch;
        }
        return new String(arr);
    }
}
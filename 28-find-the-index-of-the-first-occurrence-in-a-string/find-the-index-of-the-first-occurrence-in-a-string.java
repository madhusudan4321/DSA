class Solution {
    public int[] computeLPS(String pat){
        int n = pat.length();
        int []lps = new int[n];
        Arrays.fill(lps,0);
        int i = 1;
        int len = 0;
        while(i<n){
            if(pat.charAt(i)==pat.charAt(len)){
                len++;
                lps[i] = len;
                i++;
            }else{
                if(len!=0){
                    len = lps[len-1];
                }else{
                    lps[i]=0;
                    i++;
                }
            }
        }
        return lps;
    }
    public int strStr(String haystack, String needle) {
        int[] lps = computeLPS(needle);
        int i = 0;
        int j= 0;
        int n = haystack.length();
        int m = needle.length();
        while(i<n){
            if(haystack.charAt(i)==needle.charAt(j)){
                i++;
                j++;
            }
            if(j==m){
                return i-j;
            }else if(i<n && haystack.charAt(i)!=needle.charAt(j)){
                if(j!=0){
                    j = lps[j-1];
                }else{
                    i++;
                }
            }
        }
        return -1;
    }
}
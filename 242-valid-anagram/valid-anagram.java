class Solution {
    public boolean isAnagram(String s, String t) {
        HashMap<Character,Integer>mp = new HashMap<>();
        for(int i=0;i<s.length();i++){
            mp.put(s.charAt(i), mp.getOrDefault(s.charAt(i),0)+1);
        }
        for(int i=0;i<t.length();i++){
            char ch = t.charAt(i);
            if(!mp.containsKey(ch)) return false;
            int val = mp.get(ch);
            val--;
            if(val==0){
                mp.remove(ch);
            }else{
                mp.put(ch,val);
            }
        }
        if(mp.isEmpty()) return true;
        return false;
    }
}
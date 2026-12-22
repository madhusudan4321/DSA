class Pair{
    char ch;
    int freq;
    Pair(char ch,int freq){
        this.ch = ch;
        this.freq = freq;
    }
};
class Solution {
    public int minDeletion(String s, int k) {
        PriorityQueue<Pair>pq = new PriorityQueue<>((a,b)->Integer.compare(a.freq,b.freq));
        HashMap<Character,Integer>mp = new HashMap<>();
        for(int i=0;i<s.length();i++){
            mp.put(s.charAt(i), mp.getOrDefault(s.charAt(i),0)+1);
        }
        for(Map.Entry<Character,Integer>it:mp.entrySet()){
            pq.add(new Pair(it.getKey(),it.getValue()));
        }
        int count = 0;
        if(mp.size()>k){
            int j = 0;
            while(j<mp.size()-k){
                Pair it = pq.poll();
                count+=it.freq;
                j++;
            }
            return count;
        }
        return 0;
    }
}
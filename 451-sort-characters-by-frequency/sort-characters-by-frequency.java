class Pair{
    char ch;
    int count;
    Pair(char ch,int count){
        this.ch = ch;
        this.count = count;
    }
}
class Solution {
    public String frequencySort(String s) {
        PriorityQueue<Pair>pq = new PriorityQueue<>((a,b)->Integer.compare(b.count,a.count));
        HashMap<Character,Integer>mp = new HashMap<>();
        for(int i=0;i<s.length();i++){
            mp.put(s.charAt(i),mp.getOrDefault(s.charAt(i),0)+1);
        }
        for(Map.Entry<Character,Integer>it:mp.entrySet()){
            pq.add(new Pair(it.getKey(),it.getValue()));
        }
        String str = "";
        while(!pq.isEmpty()){
            Pair curr = pq.poll();
            str+= String.valueOf(curr.ch).repeat(curr.count); 
        }
        return str;
    }
}
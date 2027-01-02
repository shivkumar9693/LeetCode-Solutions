class Solution {
    public int secondHighest(String s) {
        PriorityQueue<Integer>pq=new PriorityQueue<>();
        Set<Integer>seen=new HashSet<>();
        for(char ch:s.toCharArray()){
            if(Character.isDigit(ch))
            {int num = ch - '0';
                if (seen.add(num)) {  
                    pq.add(num);
                    if (pq.size() > 2) {
                        pq.remove();  
                    }
                }
            }
        }
        return pq.size() == 2 ? pq.peek() : -1;
    }
}
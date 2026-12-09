class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer>pq=new PriorityQueue<>(Collections.reverseOrder());

        for(int num:stones){
            pq.offer(num);
        }

        while(pq.size()>=2){
            if(!pq.isEmpty()){
            int y=pq.poll();
            int x=pq.poll();
             if(x==y){
                continue;
            }
            y= y-x;
            pq.offer(y);
            }
            

           

        }

        return pq.size()==0?0:pq.peek();
    }
}
class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals,(a,b)->Integer.compare(a[0],b[0]));

        List<int[]>list=new ArrayList<>();
        int[] curr=intervals[0];
        list.add(curr);

        for(int[] next:intervals){
            int nextStart=next[0];
            int nextEnd=next[1];

            int currEnd=curr[1];


            if(currEnd>=nextStart){
                curr[1]=Math.max(currEnd,nextEnd);
            }
            
            else{
                curr=next;
                list.add(curr);
            }
        }

        return list.toArray(new int[list.size()][]);
         

    }
}
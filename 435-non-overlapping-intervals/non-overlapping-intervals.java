class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        Arrays.sort(intervals,(a,b)->Integer.compare(a[0],b[0]));

        int ans=0;

        int[] curr=intervals[0];

        for(int i=1;i<intervals.length;i++){

            int[] next=intervals[i];
            int nextStart=next[0];
            int nextEnd=next[1];

            int currEnd=curr[1];
            int currStart=curr[0];

            if(nextStart<currEnd){
                ans++;
                 if (nextEnd < currEnd) {
        curr = next;
    }
            }else{
                curr=next;
            }
        }
        return ans;
    }
}
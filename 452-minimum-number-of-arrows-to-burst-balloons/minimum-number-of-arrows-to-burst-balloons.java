class Solution {
    public int findMinArrowShots(int[][] points) {
        Arrays.sort(points,(a,b)->Integer.compare(a[0],b[0]));

     List<int[]>res=new ArrayList<>();
     int[] curr=points[0];
     res.add(curr);

     for(int[] index:points){
        int indexStart=index[0];
        int indexEnd=index[1];

        int currEnd=curr[1];

        if(currEnd>=indexStart){
            curr[1]=Math.min(currEnd,indexEnd);
        }else{
            curr=index;
            res.add(curr);
        }
     }
return res.size();

    }
}
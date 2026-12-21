class Solution {
    public long subArrayRanges(int[] nums) {
        
        int curr=0;
        long  sum=0;
        
        while(curr<nums.length){
            long smallest=(long)nums[curr];
            long largest=(long)nums[curr];
            for(int i=curr;i<nums.length;i++){
                smallest=Math.min(smallest,nums[i]);
                largest=Math.max(largest,nums[i]);
                sum+= largest-smallest;
            }
            curr++;
        }
        return  sum;
    }
}
class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int l=0,r=0;
        int curr=0;
        int min=Integer.MAX_VALUE;
        while(r<nums.length){
               curr+=nums[r];
             
                while(curr>=target){
                     min=Math.min(min,r-l+1);
                    curr -= nums[l];
                      l++;
                    
                }  
              
                r++; 
        }
        return min==Integer.MAX_VALUE?0:min;
    }
}
class Solution {
    public int minPairSum(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>>pair=new ArrayList<>();

        int i=0;
        int j=nums.length-1;
        
        while(i<j){
            pair.add(Arrays.asList(nums[i], nums[j]));
            i++;
            j--;
        }

        int max=Integer.MIN_VALUE;
        for(List<Integer>curr:pair){
            max=Math.max(curr.get(0)+curr.get(1),max);
        }
        return max;
    }
}
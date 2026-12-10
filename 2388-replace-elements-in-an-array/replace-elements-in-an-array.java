class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer,Integer>map=new HashMap<>();

        for(int i=0;i<nums.length;i++){
            map.put(nums[i],i);
        }
        for(int[] index:operations){
            int oldNum=index[0];
            int newNum=index[1];

            if(map.containsKey(oldNum)){
                int changeIndex=map.get(oldNum);
                nums[changeIndex]=newNum;
                map.put(newNum,changeIndex);
            }
            
        }
        return nums;
    }
}
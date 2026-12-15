class Solution {
     List<List<Integer>>res=new ArrayList<>();
    void result(int[] nums, int curr,List<Integer> list){
        if(curr==nums.length){
            res.add(new ArrayList<>(list));
            return;
        }

        list.add(nums[curr]);
        result(nums,curr+1,list);
        list.remove(list.size()-1);
        result(nums,curr+1,list);
    }


    public List<List<Integer>> subsets(int[] nums) {
       
        result(nums,0,new ArrayList<>());
        return res;
    }
}
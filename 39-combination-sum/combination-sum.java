class Solution {
    List<List<Integer>> res=new ArrayList<>();

    void sol(int start,int sum,int target,int[] nums,List<Integer>list){
        //base
         if(sum>target){
            return;
         }
         if(sum==target){
            res.add(new ArrayList<>(list));
            return;
         }

         for(int i=start;i<nums.length;i++){
            list.add(nums[i]);
            sol(i,sum+nums[i],target,nums,list);
            list.remove(list.size()-1);
         }
    }
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        sol(0,0,target,candidates,new ArrayList<>());
        return res;
    }
}
class Solution {
    List<List<Integer>>res=new ArrayList<>();

    void Sol(int[] nums,int start,int sum,int target,List<Integer>list){
        if(sum>target){
            return;
        }
        if(sum==target){
            res.add(new ArrayList<>(list));
            return;
        }

        for(int i=start;i<nums.length;i++){
            if (i > start && nums[i] == nums[i - 1]) continue;
            list.add(nums[i]);
            Sol(nums,i+1,sum+nums[i],target,list);
            list.remove(list.size()-1);
        }
    }

    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        Sol(candidates,0,0,target,new ArrayList<>());
        return res;
    }
}
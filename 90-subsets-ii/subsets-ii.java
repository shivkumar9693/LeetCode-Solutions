class Solution {
    List<List<Integer>>res=new ArrayList<>();

    void sol(int[] nums,int curr,List<Integer>list){
        if(curr==nums.length)
        {
            res.add(new ArrayList<>(list));
            return;
        }

        if(curr<nums.length){
             list.add(nums[curr]);
        }

       
        sol(nums,curr+1,list);

        list.remove(list.size()-1);
        sol(nums,curr+1,list);
        



    }

    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        sol(nums,0,new ArrayList<>());
        Set<List<Integer>>set=new HashSet<>();
        for(List<Integer>curr:res){
            set.add(curr);
        }
        List<List<Integer>> ans=new ArrayList<>();
         for(List<Integer>curr:set){
            ans.add(curr);
        }
        return ans;
    }
}
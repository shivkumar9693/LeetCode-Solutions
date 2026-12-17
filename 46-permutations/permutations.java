class Solution {
    List<List<Integer>>res=new ArrayList<>();

    void sol(int[] nums,boolean[] used,List<Integer>list){
        if(list.size()==nums.length){
            res.add(new ArrayList<>(list));
            return;
        }
        
        for(int i=0;i<nums.length;i++){
            if(used[i]){
                continue;
            }
            used[i]=true;
            list.add(nums[i]);

            sol(nums,used,list);

            list.remove(list.size()-1);
            used[i]=false;
             
        }
    }

    public List<List<Integer>> permute(int[] nums) {
        boolean[] used=new boolean[nums.length];

        sol(nums,used,new ArrayList<>());

        return res;

    }
}
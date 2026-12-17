class Solution {
    List<List<Integer>>res=new ArrayList<>();
    void solution(int[] nums,boolean[] used,List<Integer>list){

        if(list.size()==nums.length){
            res.add(new ArrayList<>(list));
            return;
        }

        for(int i=0;i<nums.length;i++){
            if(used[i]){continue;}

            used[i]=true;
            list.add(nums[i]);

            solution(nums,used,list);

            used[i]=false;
            list.remove(list.size()-1);

        }
    }
    public List<List<Integer>> permuteUnique(int[] nums) {
        boolean used[]=new boolean[nums.length];
        solution(nums,used,new ArrayList<>());

        Set<List<Integer>>set=new HashSet<>();

        for(List<Integer>list:res){
            set.add(list);
        }

        List<List<Integer>>ans=new ArrayList<>();

       for(List<Integer>list:set){
            ans.add(list);
        }
        return ans;

    }
}
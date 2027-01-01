/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    List<List<Integer>>res=new ArrayList<>();
    void sol(TreeNode root,int target,List<Integer>list){
        if(root==null){
            return ;
        }
        list.add(root.val);
        target -= root.val;

        if(root.left==null && root.right==null && target==0){
            res.add(new ArrayList<>(list));
        }

        sol(root.left,target,list);
        sol(root.right,target,list);

        list.remove(list.size()-1);
    }
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        sol(root,targetSum,new ArrayList<>());
        return res;
    }
}
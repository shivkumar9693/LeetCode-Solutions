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
    int count=0;
  void sol(TreeNode root,int large){
        if(root==null){
            return ;
        }
       

        if(root.val>=large){
            count++;
            large=root.val;
        }

        sol(root.left,large);
        sol(root.right,large);
         
    }
    public int goodNodes(TreeNode root) {
        sol(root,root.val);
        return count;
    }
}
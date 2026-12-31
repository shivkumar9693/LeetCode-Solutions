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
    boolean sol(TreeNode root,int target){
        if(root==null) return false;
        if(root.left==null && root.right==null){
            return target==root.val;
        }
        int rem=target-root.val;
        return sol(root.left,rem) || sol(root.right,rem);
    }
    public boolean hasPathSum(TreeNode root, int targetSum) {
        return sol(root,targetSum);
    }
}
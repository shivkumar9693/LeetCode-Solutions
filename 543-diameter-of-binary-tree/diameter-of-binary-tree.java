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
    int daimeter=0;
    int height(TreeNode root){
        if(root==null)return 0;

        int left=height(root.left);
        int right=height(root.right);
        daimeter=Math.max(left+right,daimeter);

        return Math.max(left,right)+1;

    }
    public int diameterOfBinaryTree(TreeNode root) {
         int h=height(root);
         return daimeter;
    }
}
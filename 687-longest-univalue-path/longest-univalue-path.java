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
    int max = 0;

    int dfs(TreeNode node) {
        if (node == null) return 0;

        int l = dfs(node.left);
        int r = dfs(node.right);

        int leftLen = 0, rightLen = 0;
        if (node.left != null && node.left.val == node.val) leftLen = l + 1;
        if (node.right != null && node.right.val == node.val) rightLen = r + 1;

        max = Math.max(max, leftLen + rightLen);    
        return Math.max(leftLen, rightLen);        
    }

    public int longestUnivaluePath(TreeNode root) {
        dfs(root);
        return max;
    }
}
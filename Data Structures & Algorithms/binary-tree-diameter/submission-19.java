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

    int res = -1;

    public int diameterOfBinaryTree(TreeNode root) {
        depthFirstSearch(root);
        return res;
    }
    
    private int depthFirstSearch(TreeNode node) {
        if (node == null) return 0;

        int left = depthFirstSearch(node.left);
        int right = depthFirstSearch(node.right);
        res = Math.max(res, left + right);
        return 1 + Math.max(left, right);
    }
}
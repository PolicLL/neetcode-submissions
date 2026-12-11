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
    boolean res = true;

    public boolean isBalanced(TreeNode root) {
        depthFirstSearch(root);
        return res;
    }

    private int depthFirstSearch(TreeNode root) {
        if (res == false) return -1;
        if (root == null) return 0;

        int left = depthFirstSearch(root.left);
        int right = depthFirstSearch(root.right);

        if (Math.abs(left - right) >= 2) {
            res = false;
        }

        return 1 + Math.max(left, right);
    }
}

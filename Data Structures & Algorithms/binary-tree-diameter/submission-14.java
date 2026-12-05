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
    int max = -1;

    public int diameterOfBinaryTree(TreeNode root) {
        if (root != null) max = 0;
        if (root.left != null || root.right != null) max = 1;

        int rootRes = iterate(root);

        if (rootRes > max)
            max = rootRes;

        return max;
    }

    private int iterate(TreeNode node) {
        if (node.left == null && node.right == null) return 0;
        if (node.left == null) return 1 + iterate(node.right);
        if (node.right == null) return 1 + iterate(node.left);

        int left = 1 + iterate(node.left);
        int right = 1 + iterate(node.right);
        int sum = left + right;

        if (sum > max)
            max = sum;

        return Math.max(left, right);
    }
}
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

    public int goodNodes(TreeNode root) {
        return iterate(root, root.val);
    }

    private int iterate(TreeNode node, int max) {
        if (node == null) return 0;
        int newMax = Math.max(max, node.val);
        if (node.val >= max) {
            return 1 + iterate(node.left, newMax) + iterate(node.right, newMax);
        }

        return 0 + iterate(node.left, newMax) + iterate(node.right, newMax);
    }

}










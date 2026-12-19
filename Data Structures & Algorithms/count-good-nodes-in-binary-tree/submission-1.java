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

    private int count = 0;

    public int goodNodes(TreeNode root) {
        iterate(root, root.val);
        return count;
    }

    private void iterate(TreeNode node, int max) {
        if (node == null) return;
        if (node.val >= max) {
            //System.out.println("node.val max " + node.val + " " + max);
            count++;
        }
        int newMax = Math.max(max, node.val);
        iterate(node.left, newMax);
        iterate(node.right, newMax);
    }
}










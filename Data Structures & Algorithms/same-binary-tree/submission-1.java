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

    boolean same = true;

    public boolean isSameTree(TreeNode p, TreeNode q) {
        iterate(p, q);
        return same;
    }

    private void iterate(TreeNode p, TreeNode q) {
        if (same == false) return;
        if (p == null && q == null) {
            return;
        }
        if (p == null || q == null) {
            same = false;
            return;
        }
        if (p.val != q.val) {
            same = false;
            return;
        }

        iterate(p.left, q.left);
        iterate(p.right, q.right);
    }
}





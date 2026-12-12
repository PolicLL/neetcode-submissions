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

    private TreeNode p, q;
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        this.p = p;
        this.q = q;
        return check(root);
    }

    public TreeNode check(TreeNode root) {
        if (p.val < q.val) {
            if (root.val >= p.val && root.val <= q.val) return root;
            if (root.val >= p.val) return check(root.left);
            else return check(root.right);
        }
        else {
            if (root.val >= q.val && root.val <= p.val) return root;
            if (root.val >= q.val) return check(root.left);
            else return check(root.right);
        }
    }
}













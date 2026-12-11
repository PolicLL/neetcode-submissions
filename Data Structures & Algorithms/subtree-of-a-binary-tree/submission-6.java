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

    boolean isThereSubtree = false;

    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
        iterate(root, subRoot);
        return isThereSubtree;
    }

    private void iterate(TreeNode main, TreeNode sub) {
        if (main == null || isThereSubtree == true) {
            return;
        }

        same = true;

        if (main.val == sub.val) {
            areSame(main, sub);

            if (same) {
                isThereSubtree = true;
            }
        }

        iterate(main.left, sub);
        iterate(main.right, sub);
    }

    boolean same = true;

    private void areSame(TreeNode main, TreeNode sub) {
        if (same == false) return;
        if (main == null && sub == null) {
            return;
        }
        if (main == null || sub == null) {
            same = false;
            return;
        } 
        if (main.val != sub.val) {
            same = false;
            return;
        }

        areSame(main.left, sub.left);
        areSame(main.right, sub.right);
    }
}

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

    private TreeNode result;

    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        check(root, p, q);
        return result;
    }

    public TreeNode check(TreeNode root, TreeNode p, TreeNode q) {
        if (p.val < q.val) {
            if (root.val >= p.val && root.val <= q.val) {
                result = root;
                return root;
            }
            if (root.val >= p.val) {
                return check(root.left, p, q);
            }
            else
                return check(root.right, p, q);
                
        }
        else {
            if (root.val >= q.val && root.val <= p.val) {
                result = root;
                return root;
            }
            if (root.val >= q.val) {
                return check(root.left, q, p);
            }
            else
                return check(root.right, q, p);
        }
        /*System.out.println("root: " + root.val);
        System.out.println("p: " + p.val);
        System.out.println("q: " + q.val); */
    
    
    }

    private void swap(TreeNode a, TreeNode b) {
        TreeNode temp = a;
        a = b;
        b = temp;
    }


}













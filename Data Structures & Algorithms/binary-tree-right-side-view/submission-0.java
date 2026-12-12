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

    List<List<Integer>> result = new ArrayList<>();

    public List<Integer> rightSideView(TreeNode root) {
        List<Integer> rights = new ArrayList<>();

        iterate(root, 0);

        for (List<Integer> temp : result) {
            rights.add(temp.get(temp.size() - 1));
        }

        return rights;
    }

    private void iterate(TreeNode node, int index) {
        if (node == null) return;

        getOrCreateList(index).add(node.val);
        iterate(node.left, index + 1);
        iterate(node.right, index + 1);
    }

    private List<Integer> getOrCreateList(int index) {
        while (result.size() <= index) {
            result.add(new ArrayList<>());
        }

        return result.get(index);
    }
}

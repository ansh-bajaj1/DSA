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

    public TreeNode subtreeWithAllDeepest(TreeNode root) {
        int[] depth = new int[1];
        return dfs(root, depth);
    }

    private TreeNode dfs(TreeNode root, int[] depth) {
        if (root == null) {
            // depth[0] = 0;
            return null;
        }
        int[] l = new int[1];
        int[] r = new int[1];

        TreeNode left = dfs(root.left, l);
        TreeNode right = dfs(root.right, r);
        depth[0] = Math.max(l[0], r[0]) + 1;

        if (l[0] > r[0]) {
            return left;
        }

        if (r[0] > l[0]) {
            return right;
        }
        return root;
    }
}

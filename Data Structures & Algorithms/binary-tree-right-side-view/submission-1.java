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
    public List<Integer> rightSideView(TreeNode root) {
        Queue<TreeNode> queue = new ArrayDeque<>();
        Set<TreeNode> seen = new HashSet<>();
        List<Integer> list = new ArrayList<>();

        if (root == null) {
            return list;
        }

        queue.offer(root);
        seen.add(root);

        while (!queue.isEmpty()) {
            int levelSize = queue.size();

            for (int i = 0; i < levelSize; i++) {
                TreeNode node = queue.poll();
                if (i == levelSize - 1) {
                    list.add(node.val);
                }

                if (node.left != null) {
                    queue.offer(node.left);
                    seen.add(node.left);
                }
                if (node.right != null) {
                    queue.offer(node.right);
                    seen.add(node.right);
                }
            }
        }

        return list;
    }
}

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
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if (root == null) {
            return null;
        }

        if (root == p || root == q) {
            return root;
        }

        if (p.val < root.val && q.val > root.val || p.val > root.val && q.val < root.val) {
            return root;
        }

        if (p.val < root.val && q.val < root.val) {
            return lowestCommonAncestor(root.left, p, q);
        }
        
        return lowestCommonAncestor(root.right, p, q);
    }
}


/*

1. If p.val and q.val are in different subtrees, the current node is the LCA

2. If p.val and q.val are in the same subtree, the current node is NOT the LCA and we should look further down in that subtree

3. If one of p.val or q.val is the current node, the current node is the LCA

    5
1       

*/
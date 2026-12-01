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
    int diameter = 0;

    public int longestUnivaluePath(TreeNode root) {
        height(root);
        return diameter; 
    }

    private int height(TreeNode node) {
        if (node == null) return 0;

        int left = height(node.left);
        int right = height(node.right);

        // Check for same values 
        if(node.left != null && node.left.val == node.val){
            left++;
        }else{
            left = 0;
        }

        if(node.right != null && node.right.val == node.val){
            right++;
        }else{
            right = 0;
        }

        diameter = Math.max(diameter, left + right);

        return Math.max(left, right); 
    }
}
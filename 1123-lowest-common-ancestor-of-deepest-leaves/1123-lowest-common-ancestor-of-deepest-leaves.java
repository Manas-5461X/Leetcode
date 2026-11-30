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
    class pair{
        int height ; 
        TreeNode root ;

        pair(int height,TreeNode root){
            this.height = height ;
            this.root = root ;
        }
    }
    public TreeNode lcaDeepestLeaves(TreeNode root) {
        if(root == null) return null;
        return helper(root).root;
    }

    private pair helper(TreeNode root){
        if(root == null) return new pair(-1,null);

        pair left = helper(root.left);
        pair right = helper(root.right);

        int currHt = 1 + Math.max(left.height,right.height);

        if(left.height > right.height){
            return new pair(currHt,left.root);
        }

        if(right.height > left.height) {
            return new pair(currHt, right.root);
        }

        return new pair(currHt, root);
    }
}
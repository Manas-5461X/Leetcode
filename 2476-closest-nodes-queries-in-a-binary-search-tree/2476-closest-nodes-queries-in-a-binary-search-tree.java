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
    // here queries is array of integers where we have to find closest values to them 
    public List<List<Integer>> closestNodes(TreeNode root, List<Integer> queries) {
        TreeSet<Integer> set = new TreeSet<>();
        List<List<Integer>> ans = new ArrayList<>();

        inorder(root,set) ;

        for(int x : queries){
            Integer left = set.floor(x);
            Integer right = set.ceiling(x);

            if(left == null){
               left = -1 ;
            }

            if(right == null){
               right = -1;
            }

            ans.add(Arrays.asList(left,right));
        }
        return ans ;
        
    }

    public void inorder(TreeNode root, TreeSet<Integer> set) {
        if(root == null) return;

        inorder(root.left, set);
        set.add(root.val);
        inorder(root.right, set);
    }
}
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
    boolean valid=true;
    public boolean isBalanced(TreeNode root) {
        is_bal(root);
        return valid;
    }
    public int is_bal(TreeNode root){
        if(root==null){
            return 0;
        }
        int left=is_bal(root.left);
        int right=is_bal(root.right);
        if(Math.abs(left-right)>1){
            valid=false;
        }
        return 1+Math.max(left,right);
    }
}
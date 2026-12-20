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
        List<Integer>ll=new ArrayList<>();
        right_view(root,1,ll);
        return ll;
    }
    int max_d=0;
    public void right_view(TreeNode root,int cl,List<Integer>ll){
        if(root==null){
            return ;
        }
        if(max_d<cl){
            ll.add(root.val);
            max_d=cl;
        }
        right_view(root.right,cl+1,ll);
        right_view(root.left,cl+1,ll);
    }
}
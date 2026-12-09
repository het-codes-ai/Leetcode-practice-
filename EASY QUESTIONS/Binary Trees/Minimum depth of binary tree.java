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
    static int min=0;
    public int minDepth(TreeNode root) {
        min=helper(root);
        return min;
    }
    public int helper(TreeNode root){
        if(root==null){
            return 0;
        } 
        int left=0,right=0;      
        if(root.left==null && root.right==null){
            return 1;
        }
        if(root.left!=null){
            left=helper(root.left);
        }
        if(root.right!=null){
            right=helper(root.right);
        }
        if(root.left==null)return right+1;
        if(root.right==null)return left+1;
        return Math.min(left,right)+1;
    }
}

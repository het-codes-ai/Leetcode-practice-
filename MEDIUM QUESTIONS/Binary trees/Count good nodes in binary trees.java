class Solution {
    int count=0;
    public int goodNodes(TreeNode root) {
        return helper(root,Integer.MIN_VALUE);
    }
    public int helper(TreeNode root, int max){
        if(root==null){
            return 0;
        }
        if(root.val>=max){
            count++;
        }
        max=Math.max(max,root.val);
        helper(root.left,max);
        helper(root.right,max);
        return count;
    }
}
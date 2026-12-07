class Solution {
    public boolean isBalanced(TreeNode root) {
        return find(root)!=-2;
    }
    public int find(TreeNode root){
        if(root==null)return -1;
        int left=find(root.left);
        int right=find(root.right);
        if(left==-2 || right==-2)return -2;
        if(Math.abs(left-right)>1)return -2;
        return Math.max(left,right)+1;
    }
}

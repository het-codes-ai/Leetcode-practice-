class Solution {
    int ans=0;
    public int height(TreeNode root){
        if(root==null){
            return 0;
        }
        int leftHt=height(root.left);
        int rightHt=height(root.right);
        int currDiam=leftHt+rightHt;
        ans=Math.max(ans,currDiam);
        return Math.max(leftHt,rightHt)+1;
    }
    public int diameterOfBinaryTree(TreeNode root) {
        height(root);
        return ans;
    }
}

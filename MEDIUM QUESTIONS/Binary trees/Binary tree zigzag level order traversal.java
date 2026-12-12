class Solution {
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> ans = new ArrayList<>();
        if(root == null) return ans;

        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);

        int level = 1;

        while(!q.isEmpty()) {
            int size = q.size();
            List<Integer> sublist = new ArrayList<>();

            for(int i = 0; i < size; i++) {
                TreeNode curr = q.poll();

                sublist.add(curr.val);

                if(curr.left != null) q.offer(curr.left);
                if(curr.right != null) q.offer(curr.right);
            }

            if(level % 2 == 0) {
                Collections.reverse(sublist);
            }

            ans.add(sublist);
            level++;
        }

        return ans;
    }
}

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
    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
         Queue<TreeNode> q = new LinkedList<>();
         q.offer(root);
         while(!q.isEmpty()){
            TreeNode curr = q.poll();
            if(isSameTree(curr,subRoot))return true;
            if(curr.left!=null)q.offer(curr.left);
            if(curr.right!=null)q.offer(curr.right);
         }
         return false;
    }

    public boolean isSameTree(TreeNode r1, TreeNode r2){
        Queue<TreeNode[]> q = new LinkedList<>();
        q.offer(new TreeNode[]{r1,r2});
        while(!q.isEmpty()){
            TreeNode[] nodes = q.poll();
            TreeNode node1 = nodes[0];
            TreeNode node2 = nodes[1];
            if(node1==null && node2 == null){
                continue;
            }
            if(node1==null || node2 == null || node1.val != node2.val){
                return false;
            }
            q.offer(new TreeNode[]{node1.left,node2.left});
            q.offer(new TreeNode[]{node1.right,node2.right});
        }
        return true;
    }
}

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
    public boolean isSameTree(TreeNode p, TreeNode q) {
        Queue<TreeNode[]>queue = new LinkedList<>();
        queue.offer(new TreeNode[]{p,q});

        while(!queue.isEmpty()){
            TreeNode[] pair = queue.poll();
            TreeNode pNode = pair[0], qNode = pair[1];
            if(pNode==null && qNode==null){
                continue;
            }
            if(pNode==null || qNode==null || pNode.val != qNode.val){
                return false;
            }
            queue.offer(new TreeNode[]{pNode.left,qNode.left});
            queue.offer(new TreeNode[]{pNode.right,qNode.right});
        }
        return true;
    }
}

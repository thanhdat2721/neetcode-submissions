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
    public boolean isBalanced(TreeNode root) {
        Stack<TreeNode> st = new Stack<>();
        Map<TreeNode, Integer> m = new HashMap<>();
        TreeNode node = root, last = null;

        while(!st.isEmpty() || node !=null){
            if(node!=null){
                st.push(node);
                node = node.left;
            }else{
                node = st.peek();
                if(node.right==null || last == node.right){
                    st.pop();
                    int left = m.getOrDefault(node.left,0);
                    int right = m.getOrDefault(node.right,0);
                    if(Math.abs(left-right)>1)return false;
                    m.put(node,1+Math.max(left,right));
                    last = node;
                    node = null;
                }else{
                    node = node.right;
                }
            }
        }
        return true;
    }
}

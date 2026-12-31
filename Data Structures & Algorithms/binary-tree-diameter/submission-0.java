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
    public int diameterOfBinaryTree(TreeNode root) {
        Stack<TreeNode> st = new Stack<>();
        Map<TreeNode,int[]> m = new HashMap<>();
        m.put(null,new int[]{0,0});
        st.push(root);

        while(!st.isEmpty()){
            TreeNode node = st.peek();
            if(node.left!=null && !m.containsKey(node.left)){
                st.push(node.left);
            }else if(node.right!=null && !m.containsKey(node.right)){
                st.push(node.right);
            }else{
                node = st.pop();
                int[] leftData = m.get(node.left);
                int[] rightData = m.get(node.right);

                int leftHeight = leftData[0], leftDiameter = leftData[1];
                int rightHeight = rightData[0], rightDiameter = rightData[1];
                int height = 1 + Math.max(leftHeight, rightHeight);
                int diameter = Math.max(leftHeight+rightHeight
                                ,Math.max(leftDiameter,rightDiameter));
                m.put(node,new int[]{height,diameter});
            }
        }
        return m.get(root)[1];
    }
}

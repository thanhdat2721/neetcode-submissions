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
    public int kthSmallest(TreeNode root, int k) {
        // List<Integer> res = new ArrayList<>();
        // dfs(root,res);
        // return res.get(k-1);
        // Stack<TreeNode>st = new Stack<>();
        // TreeNode curr = root;
        // while(!st.isEmpty() || curr!=null){
        //     while(curr!=null){
        //         st.push(curr);
        //         curr = curr.left;
        //     }
        //     curr = st.pop();
        //     k--;
        //     if(k==0)return curr.val;
        //     curr = curr.right;
        // }

        TreeNode curr = root;
        while(curr!=null){
            if(curr.left==null){
                k--;
                if(k==0)return curr.val;
                curr = curr.right;
            }else{
                TreeNode node = curr.left;
                while(node.right!=null && node.right!=curr){
                    node = node.right;
                }
                if(node.right==null){
                    node.right = curr;
                    curr = curr.left;
                }else{
                    node.right = null;
                    k--;
                    if(k==0)return curr.val;
                    curr = curr.right;
                }
            }
        }
        return -1;
    }

    public void dfs(TreeNode root, List<Integer>res){
        if(root==null)return;

        dfs(root.left,res);
        res.add(root.val);
        dfs(root.right,res);
    }
}

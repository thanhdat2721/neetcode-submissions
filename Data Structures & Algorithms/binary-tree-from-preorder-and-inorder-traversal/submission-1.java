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
    int pre_idx = 0;
    Map<Integer,Integer> m = new HashMap<>();
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        for(int i=0;i<inorder.length;i++){
            m.put(inorder[i],i);
        }
        return dfs(preorder,0,inorder.length-1);
        // if(preorder.length==0 || inorder.length==0)return null;

        // TreeNode root = new TreeNode(preorder[0]);
        // int mid = -1;
        // for(int i=0;i<inorder.length;i++){
        //     if(inorder[i]==preorder[0]){
        //         mid=i;
        //         break;
        //     }
        // }
        // int[] leftPreorder = Arrays.copyOfRange(preorder,1,mid+1);
        // int[] leftInorder = Arrays.copyOfRange(inorder,0,mid);
        // root.left = buildTree(leftPreorder,leftInorder);

        // int[] rightPreorder = Arrays.copyOfRange(preorder,mid+1,preorder.length);
        // int[] rightInorder = Arrays.copyOfRange(inorder,mid+1,inorder.length);
        // root.right = buildTree(rightPreorder,rightInorder);
        // return root;
    }
    public TreeNode dfs(int[] preorder, int l, int r){
        if(l>r)return null;
        int root_val = preorder[pre_idx++];
        TreeNode root = new TreeNode(root_val);
        int mid = m.get(root_val);
        root.left = dfs(preorder,l,mid-1);
        root.right = dfs(preorder,mid+1,r);
        return root;
    }
}

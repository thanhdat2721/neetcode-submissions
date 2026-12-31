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
        //  Queue<TreeNode> q = new LinkedList<>();
        //  q.offer(root);
        //  while(!q.isEmpty()){
        //     TreeNode curr = q.poll();
        //     if(isSameTree(curr,subRoot))return true;
        //     if(curr.left!=null)q.offer(curr.left);
        //     if(curr.right!=null)q.offer(curr.right);
        //  }
        //  return false;
        String rootString = serialize(root);
        String subRootString = serialize(subRoot);
        String combined = subRootString + "|" + rootString;
        int[] z_values = z_string(combined);

        int sub_length = subRootString.length();
        for(int i=sub_length+1;i<combined.length();i++){
            if(z_values[i]== sub_length)return true;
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

    public String serialize(TreeNode root){
        if(root==null)return "$#";
        return "$" + root.val + serialize(root.left) + serialize(root.right);
    }

    public int[] z_string(String s){
        int[] z = new int[s.length()];
        int l = 0, r=0, n = s.length();
        for(int i=1;i<n;i++){
            if(i<=r){
                z[i] = Math.min(z[i-l],r-i+1);
            }
            while(i+z[i]<n && s.charAt(z[i]) == s.charAt(i+z[i])){
                z[i]++;
            }
            if(i+z[i]-1>r){
                l = i;
                r = i+z[i]-1;
            }
        }
        return z;
    }
}

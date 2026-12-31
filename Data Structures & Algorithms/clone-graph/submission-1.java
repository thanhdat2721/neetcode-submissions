/*
Definition for a Node.
class Node {
    public int val;
    public List<Node> neighbors;
    public Node() {
        val = 0;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val) {
        val = _val;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val, ArrayList<Node> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
}
*/

class Solution {
    public Node cloneGraph(Node node) {
        if(node==null)return node;
        Map<Node,Node> oldToNew = new HashMap<>();
        oldToNew.put(node,new Node(node.val));
        Queue<Node> q = new LinkedList<>();
        q.offer(node);

        while(!q.isEmpty()){
            Node currNode =q.poll();

            for(Node neigh : currNode.neighbors){
                if(!oldToNew.containsKey(neigh)){
                    oldToNew.put(neigh, new Node(neigh.val));
                    q.offer(neigh);
                }
                oldToNew.get(currNode).neighbors.add(oldToNew.get(neigh));
            }
        }
        return oldToNew.get(node);
    }


}
class LRUCache {
    //ArrayList<int[]>cache;
    Map<Integer,Node> cache;
    int capacity;
    Node left;
    Node right;
    public LRUCache(int capacity) {
        this.capacity = capacity;
        cache = new HashMap<>();
        this.left = new Node(0,0);
        this.right = new Node(0,0);
        this.left.next = this.right;
        this.right.prev = this.left;
        //cache = new ArrayList<>();
    }

    public void remove(Node node){
        Node pNode = node.prev;
        Node nNode = node.next;
        nNode.prev = pNode;
        pNode.next = nNode;
    }

    public void insert(Node node){
        Node pRight = this.right.prev;
        pRight.next = node;
        node.prev = pRight;
        node.next = this.right;
        this.right.prev = node;
    }
    
    public int get(int key) {
        if(cache.containsKey(key)){
            Node node = cache.get(key);
            remove(node);
            insert(node);
            return node.val;
        }
        return -1;
        // for(int i=0;i<cache.size();i++){
        //     if(cache.get(i)[0]==key){
        //         int[] tmp = cache.get(i);
        //         cache.remove(i);
        //         cache.add(tmp);
        //         return tmp[1];
        //     }
        // }
        // return -1;
    }
    
    public void put(int key, int value) {
        if(cache.containsKey(key)){
            remove(cache.get(key));
        }
        Node newNode = new Node(key,value);
        cache.put(key,newNode);
        insert(newNode);
        if(cache.size()>this.capacity){
            Node lru = this.left.next;
            remove(lru);
            cache.remove(lru.key);
        }
        //  for(int i=0;i<cache.size();i++){
        //     if(cache.get(i)[0]==key){
        //         int[] tmp = cache.get(i);
        //         tmp[1] = value;
        //         cache.remove(i);
        //         cache.add(tmp);
        //         return;
        //     }
        //  }
        //  if(this.capacity==cache.size()){
        //     cache.remove(0);
        //  }
        //  cache.add(new int[]{key,value});
    }
}

class Node{
    int key;
    int val;
    Node prev;
    Node next;

    public Node(int key, int val){
        this.key = key;
        this.val = val;
        this.prev = null;
        this.next = null;
    }
}

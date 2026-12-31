class LRUCache {
    ArrayList<int[]>cache;
    int capacity;
    public LRUCache(int capacity) {
        this.capacity = capacity;
        cache = new ArrayList<>();
    }
    
    public int get(int key) {
        for(int i=0;i<cache.size();i++){
            if(cache.get(i)[0]==key){
                int[] tmp = cache.get(i);
                cache.remove(i);
                cache.add(tmp);
                return tmp[1];
            }
        }
        return -1;
    }
    
    public void put(int key, int value) {
         for(int i=0;i<cache.size();i++){
            if(cache.get(i)[0]==key){
                int[] tmp = cache.get(i);
                tmp[1] = value;
                cache.remove(i);
                cache.add(tmp);
                return;
            }
         }
         if(this.capacity==cache.size()){
            cache.remove(0);
         }
         cache.add(new int[]{key,value});
    }
}

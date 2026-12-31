class TimeMap {
    Map<String,List<Pair>> keyStore;
    public TimeMap() {
        keyStore = new HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {
        keyStore.computeIfAbsent(key,k->new ArrayList<>()).add(new Pair(timestamp,value));
    }
    
    public String get(String key, int timestamp) {
        List<Pair> values = keyStore.getOrDefault(key,new ArrayList<>());
        int left = 0;
        int right = values.size()-1;
        String result = "";

        while(left<=right){
            int mid = left + (right-left)/2;
            if(values.get(mid).getTimestamp()<=timestamp){
                result = values.get(mid).getValue();
                left = mid+1;
            }else right = mid-1;
        }
        return result;
    }

    class Pair {
        int timestamp;
        String value;

        public Pair(int timestamp, String value){
            this.timestamp = timestamp;
            this.value = value;
        }

        public int getTimestamp(){
            return this.timestamp;
        }

        public String getValue(){
            return this.value;
        }
    }
}

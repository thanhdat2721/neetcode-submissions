class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String,ArrayList<String>> m = new HashMap<>();

        for(String s:strs){
            int[] count = new int[26];

            for(char c: s.toCharArray()){
                count[c-'a']++;
            }

            String id = Arrays.toString(count);
            m.putIfAbsent(id,new ArrayList<>());
            m.get(id).add(s);
        }

        return new ArrayList<>(m.values());
    }
}
